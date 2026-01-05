package services;

import Exceptions.InvalidInputException;
import Exceptions.NotFoundException;
import Exceptions.ValidationException;
import interfaces.RouteRepository;
import models.Route;
import utils.InputValidator;
import utils.LogWriter;

import java.util.List;

public class RouteService {

    private final RouteRepository repo;

    public RouteService(RouteRepository repo) {
        this.repo = repo;
    }

    public Route addRoute(String fromCity, String toCity, int distance) {

        if (!InputValidator.isValidCity(fromCity))
            throw new InvalidInputException("Invalid source city.");

        if (!InputValidator.isValidCity(toCity))
            throw new InvalidInputException("Invalid destination city.");

        if (fromCity.equalsIgnoreCase(toCity))
            throw new ValidationException("Source and destination must be different.");

        if (!InputValidator.isValidDistance(distance))
            throw new InvalidInputException("Distance must be positive.");

        // Check duplicate entry
        if (repo.getByCities(fromCity, toCity) != null)
            throw new ValidationException("Route already exists.");

        Route r = new Route(fromCity, toCity, distance);
        LogWriter.write("Route added: " + fromCity + " -> " + toCity +
                ", Distance=" + distance);

        return repo.add(r);
    }

    public Route getRoute(String fromCity, String toCity) {
        Route r = repo.getByCities(fromCity, toCity);
        if (r == null)
            throw new NotFoundException("Route not found.");
        return r;
    }

    public List<Route> getAllRoutes() {
        return repo.getAll();
    }

    public boolean updateRoute(String fromCity, String toCity, int newDistance) {

        Route existing = repo.getByCities(fromCity, toCity);
        if (existing == null)
            throw new NotFoundException("Route not found.");

        if (!InputValidator.isValidDistance(newDistance))
            throw new InvalidInputException("Distance must be positive.");

        existing.setDistance(newDistance);
        LogWriter.write("Route updated: " + fromCity + " -> " + toCity +
                ", NewDistance=" + newDistance);

        return repo.update(existing);
    }

    public boolean deleteRoute(String fromCity, String toCity) {

        Route r = repo.getByCities(fromCity, toCity);
        if (r == null)
            throw new NotFoundException("Route not found.");

        LogWriter.write("Route deleted: " + fromCity + " -> " + toCity);
        return repo.delete(fromCity, toCity);
    }
}

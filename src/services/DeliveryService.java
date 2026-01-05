package services;

import Exceptions.InvalidInputException;
import Exceptions.NotFoundException;
import Exceptions.ValidationException;
import interfaces.DeliveryRepository;
import interfaces.DriverRepository;
import interfaces.PackageRepository;
import interfaces.RouteRepository;
import models.Delivery;
import models.Route;
import models.RouteResult;
import models.enums.DeliveryStatus;
import utils.CppDijkstraRunner;
import utils.InputValidator;
import utils.LogWriter;

import java.util.List;

public class DeliveryService {

    private final DeliveryRepository deliveryRepo;
    private final DriverRepository driverRepo;
    private final PackageRepository packageRepo;
    private final RouteRepository routeRepo;

    public DeliveryService(DeliveryRepository deliveryRepo,
                           DriverRepository driverRepo,
                           PackageRepository packageRepo,
                           RouteRepository routeRepo) {

        this.deliveryRepo = deliveryRepo;
        this.driverRepo = driverRepo;
        this.packageRepo = packageRepo;
        this.routeRepo = routeRepo;
    }

    // ---------------- CREATE DELIVERY ----------------

    public Delivery createDelivery(int packageId,
                                   int driverId,
                                   String sourceCity,
                                   String destinationCity,
                                   DeliveryStatus status) {

        // validate cities
        if (!InputValidator.isValidCity(sourceCity))
            throw new InvalidInputException("Invalid source city.");

        if (!InputValidator.isValidCity(destinationCity))
            throw new InvalidInputException("Invalid destination city.");

        // business rule
        if (sourceCity.equalsIgnoreCase(destinationCity))
            throw new ValidationException("Source and destination cannot be the same.");

        // check driver exists
        if (driverRepo.getById(driverId) == null)
            throw new NotFoundException("Driver does not exist.");

        // check package exists
        if (packageRepo.getById(packageId) == null)
            throw new NotFoundException("Package does not exist.");

        // build graph input for C++ Dijkstra
        List<Route> routes = routeRepo.getAll();
        int routeCount = routes.size();

        StringBuilder sb = new StringBuilder();
        sb.append(routeCount).append(" ").append(routeCount).append("\n");

        for (Route r : routes) {
            sb.append(r.getFromCity()).append(" ")
                    .append(r.getToCity()).append(" ")
                    .append(r.getDistance()).append("\n");
        }

        sb.append(sourceCity).append(" ").append(destinationCity).append("\n");

        RouteResult result = CppDijkstraRunner.findShortestRoute(sb.toString());

        if (result.getDistance() == -1) {
            throw new ValidationException("No route found between cities.");
        }

        Delivery d = new Delivery(
                0,
                packageId,
                driverId,
                sourceCity,
                destinationCity,
                status,
                result.getDistance(),
                result.getPath()
        );

        LogWriter.write(
                "Delivery created: ID=" + d.getDeliveryId() +
                        ", Package=" + packageId +
                        ", Driver=" + driverId +
                        ", From=" + sourceCity +
                        ", To=" + destinationCity +
                        ", Status=" + status
        );

        return deliveryRepo.add(d);
    }

    // ---------------- GET ----------------

    public Delivery getDeliveryById(int id) {
        Delivery d = deliveryRepo.getById(id);
        if (d == null)
            throw new NotFoundException("Delivery not found.");
        return d;
    }

    public List<Delivery> getAllDeliveries() {
        return deliveryRepo.getAll();
    }

    // ---------------- UPDATE ----------------

    public boolean updateDelivery(int id,
                                  int packageId,
                                  int driverId,
                                  String sourceCity,
                                  String destinationCity,
                                  DeliveryStatus status) {

        Delivery existing = deliveryRepo.getById(id);
        if (existing == null)
            throw new NotFoundException("Delivery not found.");

        if (!InputValidator.isValidCity(sourceCity))
            throw new InvalidInputException("Invalid source city.");

        if (!InputValidator.isValidCity(destinationCity))
            throw new InvalidInputException("Invalid destination city.");

        if (sourceCity.equalsIgnoreCase(destinationCity))
            throw new ValidationException("Source and destination cannot be the same.");

        if (driverRepo.getById(driverId) == null)
            throw new NotFoundException("Driver does not exist.");

        if (packageRepo.getById(packageId) == null)
            throw new NotFoundException("Package does not exist.");

        existing.setPackageId(packageId);
        existing.setDriverId(driverId);
        existing.setSourceCity(sourceCity);
        existing.setDestinationCity(destinationCity);
        existing.setStatus(status); // ✅ ENUM FIX

        LogWriter.write(
                "Delivery updated: ID=" + id +
                        ", Package=" + packageId +
                        ", Driver=" + driverId +
                        ", From=" + sourceCity +
                        ", To=" + destinationCity +
                        ", NewStatus=" + status
        );

        return deliveryRepo.update(existing);
    }

    // ---------------- DELETE ----------------

    public boolean deleteDelivery(int id) {

        if (deliveryRepo.getById(id) == null)
            throw new NotFoundException("Delivery not found.");

        LogWriter.write("Delivery deleted: ID=" + id);
        return deliveryRepo.delete(id);
    }
}

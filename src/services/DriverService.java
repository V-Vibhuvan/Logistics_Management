package services;

import Exceptions.InvalidInputException;
import Exceptions.NotFoundException;
import interfaces.DriverRepository;
import models.Driver;
import utils.InputValidator;
import utils.LogWriter;

import java.util.List;

public class DriverService {

    private final DriverRepository repo;

    public DriverService(DriverRepository repo) {
        this.repo = repo;
    }

    public Driver addDriver(String name, String phone, String licenseNo) {

        if (!InputValidator.isValidName(name))
            throw new InvalidInputException("Invalid driver name.");

        if (!InputValidator.isValidPhone(phone))
            throw new InvalidInputException("Invalid phone number.");

        if (!InputValidator.isValidName(licenseNo))
            throw new InvalidInputException("License number cannot be empty.");

        Driver d = new Driver(0, name, phone, licenseNo);
        LogWriter.write("Driver created: ID=" + d.getDriverId() +
                ", Name=" + name +
                ", Phone=" + phone);

        return repo.add(d);
    }

    public Driver getDriverById(int id) {
        return repo.getById(id);
    }

    public List<Driver> getAllDrivers() {
        return repo.getAll();
    }

    public boolean updateDriver(int id, String name, String phone, String licenseNo) {

        Driver d = repo.getById(id);
        if (d == null)
            throw new NotFoundException("Driver not found.");

        if (!InputValidator.isValidName(name))
            throw new InvalidInputException("Invalid name.");

        if (!InputValidator.isValidPhone(phone))
            throw new InvalidInputException("Invalid phone number.");

        if (!InputValidator.isValidName(licenseNo))
            throw new InvalidInputException("Invalid license number.");

        // Update values
        d.setName(name);
        d.setPhone(phone);
        d.setLicenseNo(licenseNo);
        LogWriter.write("Driver updated: ID=" + id +
                ", Name=" + name +
                ", Phone=" + phone +
                ", License=" + licenseNo);


        return repo.update(d);
    }


    public boolean deleteDriver(int id) {

        Driver d = repo.getById(id);
        if (d == null)
            throw new NotFoundException("Driver not found.");

        LogWriter.write("Driver deleted: ID=" + id);
        return repo.delete(id);
    }

}

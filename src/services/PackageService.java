package services;

import Exceptions.InvalidInputException;
import Exceptions.NotFoundException;
import interfaces.PackageRepository;
import models.PackageItem;
import models.enums.PackageStatus;
import utils.InputValidator;
import utils.LogWriter;

import java.util.List;

public class PackageService {

    private final PackageRepository repo;

    public PackageService(PackageRepository repo) {
        this.repo = repo;
    }

    // ---------------- ADD ----------------

    public PackageItem addPackage(int customerId,
                                  double weight,
                                  PackageStatus status) {

        if (!InputValidator.isValidWeight(weight))
            throw new InvalidInputException("Weight must be positive.");

        PackageItem p = new PackageItem(
                0,
                status,
                weight,
                customerId
        );

        LogWriter.write(
                "Package created: ID=" + p.getPackageId() +
                        ", Customer=" + customerId +
                        ", Weight=" + weight +
                        ", Status=" + status
        );

        return repo.add(p);
    }

    // ---------------- GET ----------------

    public PackageItem getPackageById(int id) {
        PackageItem p = repo.getById(id);
        if (p == null)
            throw new NotFoundException("Package not found.");
        return p;
    }

    public List<PackageItem> getAllPackages() {
        return repo.getAll();
    }

    // ---------------- UPDATE ----------------

    public boolean updatePackage(int id,
                                 int customerId,
                                 double weight,
                                 PackageStatus status) {

        PackageItem existing = repo.getById(id);
        if (existing == null)
            throw new NotFoundException("Package not found.");

        if (!InputValidator.isValidWeight(weight))
            throw new InvalidInputException("Invalid weight.");

        existing.setCustomerId(customerId);
        existing.setWeight(weight);
        existing.setStatus(status);

        LogWriter.write(
                "Package updated: ID=" + id +
                        ", NewStatus=" + status +
                        ", NewWeight=" + weight +
                        ", Customer=" + customerId
        );

        return repo.update(existing);
    }

    // ---------------- DELETE ----------------

    public boolean deletePackage(int id) {

        if (repo.getById(id) == null)
            throw new NotFoundException("Package not found.");

        LogWriter.write("Package deleted: ID=" + id);
        return repo.delete(id);
    }
}

package interfaces;

import models.Driver;

import java.util.List;

public interface DriverRepository {

    Driver add(Driver d);
    Driver getById(int id);
    List<Driver> getAll();
    boolean update(Driver d);
    boolean delete(int id);
    void save();
}

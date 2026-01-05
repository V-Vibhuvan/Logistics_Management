package interfaces;

import models.Delivery;

import java.util.List;

public interface DeliveryRepository {

    Delivery add(Delivery d);
    Delivery getById(int id);
    List<Delivery> getAll();
    boolean update(Delivery d);
    boolean delete(int id);
    void save();
}

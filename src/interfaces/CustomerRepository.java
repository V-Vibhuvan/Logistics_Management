package interfaces;

import models.Customer;
import java.util.List;

public interface CustomerRepository {
    Customer add(Customer c);
    Customer getById(int id);
    List<Customer> getAll();
    boolean update(Customer c);
    boolean delete(int id);

    void save();

}

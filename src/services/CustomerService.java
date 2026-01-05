package services;

import Exceptions.InvalidInputException;
import Exceptions.NotFoundException;
import interfaces.CustomerRepository;
import models.Customer;
import utils.InputValidator;
import utils.LogWriter;

import java.util.List;

public class CustomerService {

    private CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer addCustomer(String name, String phone, String address) {
        if(!InputValidator.isValidName(name)){
            throw new InvalidInputException("Name cannot be empty");
        }

        if(!InputValidator.isValidPhone(phone)){
            throw new InvalidInputException("Phone number must be 10 digits");
        }

        if(!InputValidator.isValidName(address)){
            throw new InvalidInputException("Address cannot be Empty");
        }

        Customer c = new Customer(0, name, phone, address);
        LogWriter.write("Customer created: ID=" + c.getCustomerId() +
                ", Name=" + name +
                ", Phone=" + phone);

        return repo.add(c);
    }

    public Customer getCustomerById(int id) {
        return repo.getById(id);
    }

    public List<Customer> getAllCustomers() {
        return repo.getAll();
    }

    public boolean updateCustomer(int id, String name, String phone, String address) {
        Customer existing = repo.getById(id);
        if(existing == null){
            throw new NotFoundException("Customer Not Found");
        }
        if(!InputValidator.isValidName(name)){
            throw new InvalidInputException("Invalid name");
        }
        if(!InputValidator.isValidPhone(phone)){
            throw new InvalidInputException("Invalid phone");
        }

        existing.setName(name);
        existing.setPhone(phone);
        existing.setAddress(address);
        LogWriter.write("Customer updated: ID=" + id +
                ", Name=" + name +
                ", Phone=" + phone +
                ", Address=" + address);


        return repo.update(existing);
    }

    public boolean deleteCustomer(int id) {
        if (repo.getById(id) == null)
            throw new NotFoundException("Customer not found.");
        LogWriter.write("Customer deleted: ID=" + id);
        return repo.delete(id);
    }
}

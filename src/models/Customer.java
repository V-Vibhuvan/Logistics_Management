package models;
import java.io.Serializable;

public class Customer extends Person {
    private static final long serialVersionUID = 1L;

    private int customerId;
    private String address;

    public Customer(int customerId,String name,String phone,String address){
        super(name,phone);
        this.customerId = customerId;
        this.address = address;
    }

    public int getCustomerId(){
        return customerId;
    }
    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + customerId +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

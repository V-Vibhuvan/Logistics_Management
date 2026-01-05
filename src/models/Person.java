package models;

import java.io.Serializable;

public abstract class Person implements Serializable {

    private static final long serialVersionUID = 1L;
    protected String name;
    protected String phone;

    public Person(String name,String phone){
        this.name = name;
        this.phone = phone;
    }

    public String getName(){return name;}
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    @Override
    public String toString() {
        return "name='" + name + "', phone='" + phone + "'";
    }

}

package org.example.entity;

public class Customer extends Person {
    private String address;
    private String pincode;

    public Customer() {
        super();
    }

    // Constructor without id (for INSERT)
    public Customer(String firstname, String lastname, String phone, String address, String pincode) {
        super(firstname, lastname, phone);
        this.address = address;
        this.pincode = pincode;
    }

    // Constructor with id (for SELECT / UPDATE)
    public Customer(int id, String firstname, String lastname, String phone, String address, String pincode) {
        super(id, firstname, lastname, phone);
        this.address = address;
        this.pincode = pincode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override
    public String toString() {
        return "Customer [ id = " + getId() + ", firstname = " + getFirstname() + ", lastname = " + getLastname() +
                ", phone = " + getPhone() + ", address = " + address + ", pincode = " + pincode + " ]";
    }
}

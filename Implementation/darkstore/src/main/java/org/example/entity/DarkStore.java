package org.example.entity;

public class DarkStore {
    private int id;
    private String name;
    private String address;
    private String pincode;
    private String phone;
    private String status;

    public DarkStore() {
        this.status = "open";
    }

    // Constructor without id (for INSERT)
    public DarkStore(String name, String address, String pincode, String phone, String status) {
        this.name = name;
        this.address = address;
        this.pincode = pincode;
        this.phone = phone;
        this.status = status;
    }

    // Constructor with id (for SELECT / UPDATE)
    public DarkStore(int id, String name, String address, String pincode, String phone, String status) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.pincode = pincode;
        this.phone = phone;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "DarkStore [id = " + id + ", name = " + name + ", address = " + address +
                ", pincode = " + pincode + ", phone = " + phone + ", status = " + status + "]";
    }
}

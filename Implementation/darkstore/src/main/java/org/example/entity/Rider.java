package org.example.entity;

public class Rider extends Person{
    private int darkStoreId;
    private String status;
    private String vehicleType;

    public Rider() {
        super();
        this.status = "available";
    }

    // Constructor without id (for INSERT)
    public Rider(int darkStoreId, String firstname, String lastname, String phone, String status, String vehicleType) {
        super(firstname, lastname, phone);
        this.darkStoreId = darkStoreId;
        this.status = status;
        this.vehicleType = vehicleType;
    }

    // Constructor with id (for SELECT / UPDATE)
    public Rider(int id, int darkStoreId, String firstname, String lastname, String phone, String status, String vehicleType) {
        super(id, firstname, lastname, phone);
        this.darkStoreId = darkStoreId;
        this.status = status;
        this.vehicleType = vehicleType;
    }

    public int getDarkStoreId() {
        return darkStoreId;
    }

    public void setDarkStoreId(int darkStoreId) {
        this.darkStoreId = darkStoreId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Rider [id = " + getId() + ", darkStoreId = " + darkStoreId + ", firstname = " + getFirstname() +
                ", lastname = " + getLastname() + ", phone = " + getPhone() + ", status = " + status +
                ", vehicleType = " + vehicleType + "]";
    }
}

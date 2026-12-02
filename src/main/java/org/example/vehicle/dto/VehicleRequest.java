package org.example.vehicle.dto;

public class VehicleRequest {

    private String brand;
    private String model;
    private Integer year;
    private String plateNumber;
    private String vin;
    private String fuelType;

    public VehicleRequest() {
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public Integer getYear() {
        return year;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getVin() {
        return vin;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }
}
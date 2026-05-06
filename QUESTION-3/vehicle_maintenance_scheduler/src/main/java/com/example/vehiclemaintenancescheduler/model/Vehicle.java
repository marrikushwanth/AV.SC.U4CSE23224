package com.example.vehiclemaintenancescheduler.model;

public class Vehicle {

    private Long vehicleId;
    private String owner;
    private String registrationNumber;
    private String serviceDate;
    private boolean dueForService;

    public Vehicle() {
    }

    public Vehicle(Long vehicleId, String owner, String registrationNumber, String serviceDate, boolean dueForService) {
        this.vehicleId = vehicleId;
        this.owner = owner;
        this.registrationNumber = registrationNumber;
        this.serviceDate = serviceDate;
        this.dueForService = dueForService;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(String serviceDate) {
        this.serviceDate = serviceDate;
    }

    public boolean isDueForService() {
        return dueForService;
    }

    public void setDueForService(boolean dueForService) {
        this.dueForService = dueForService;
    }
}
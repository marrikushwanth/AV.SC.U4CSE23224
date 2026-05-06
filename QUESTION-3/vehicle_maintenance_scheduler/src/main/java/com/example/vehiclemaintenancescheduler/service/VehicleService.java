package com.example.vehiclemaintenancescheduler.service;

import com.example.vehiclemaintenancescheduler.model.Vehicle;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class VehicleService {

    private final Map<Long, Vehicle> records = new HashMap<>();
    private Long currentId = 1L;

    public Vehicle saveVehicle(Vehicle vehicle) {
        vehicle.setVehicleId(currentId++);
        records.put(vehicle.getVehicleId(), vehicle);
        return vehicle;
    }

    public List<Vehicle> fetchVehicles() {
        return new ArrayList<>(records.values());
    }

    public Vehicle fetchVehicle(Long id) {
        return records.get(id);
    }

    public Vehicle modifyVehicle(Long id, Vehicle updatedVehicle) {

        Vehicle existingVehicle = records.get(id);

        if(existingVehicle != null) {
            existingVehicle.setOwner(updatedVehicle.getOwner());
            existingVehicle.setRegistrationNumber(updatedVehicle.getRegistrationNumber());
            existingVehicle.setServiceDate(updatedVehicle.getServiceDate());
            existingVehicle.setDueForService(updatedVehicle.isDueForService());
        }

        return existingVehicle;
    }

    public Vehicle completeService(Long id) {

        Vehicle vehicle = records.get(id);

        if(vehicle != null) {
            vehicle.setDueForService(false);
        }

        return vehicle;
    }

    public boolean removeVehicle(Long id) {
        return records.remove(id) != null;
    }

    public List<Vehicle> servicePendingVehicles() {

        List<Vehicle> pendingList = new ArrayList<>();

        for(Vehicle vehicle : records.values()) {
            if(vehicle.isDueForService()) {
                pendingList.add(vehicle);
            }
        }

        return pendingList;
    }
}
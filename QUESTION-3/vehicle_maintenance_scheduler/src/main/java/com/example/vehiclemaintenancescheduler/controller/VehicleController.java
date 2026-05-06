package com.example.vehiclemaintenancescheduler.controller;

import com.example.vehiclemaintenancescheduler.model.Vehicle;
import com.example.vehiclemaintenancescheduler.service.VehicleService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garage")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(vehicleService.saveVehicle(vehicle));
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> displayVehicles() {
        return ResponseEntity.ok(vehicleService.fetchVehicles());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> displayVehicle(@PathVariable Long id) {

        Vehicle vehicle = vehicleService.fetchVehicle(id);

        if(vehicle != null) {
            return ResponseEntity.ok(vehicle);
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> editVehicle(@PathVariable Long id, @RequestBody Vehicle vehicle) {

        Vehicle updatedVehicle = vehicleService.modifyVehicle(id, vehicle);

        if(updatedVehicle != null) {
            return ResponseEntity.ok(updatedVehicle);
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<Vehicle> finishService(@PathVariable Long id) {

        Vehicle vehicle = vehicleService.completeService(id);

        if(vehicle != null) {
            return ResponseEntity.ok(vehicle);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eraseVehicle(@PathVariable Long id) {

        boolean removed = vehicleService.removeVehicle(id);

        if(removed) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/pending")
    public ResponseEntity<List<Vehicle>> pendingServices() {
        return ResponseEntity.ok(vehicleService.servicePendingVehicles());
    }
}
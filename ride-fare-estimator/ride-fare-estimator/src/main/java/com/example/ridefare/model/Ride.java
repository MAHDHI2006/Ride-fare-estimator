
package com.example.ridefare.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "rides")
public class Ride {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleType;
    private double distanceKm;
    private double durationMin;
    private double totalFare;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Ride() {}

    public Ride(String vehicleType, double distanceKm, double durationMin, double totalFare) {
        this.vehicleType = vehicleType;
        this.distanceKm = distanceKm;
        this.durationMin = durationMin;
        this.totalFare = totalFare;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public double getDistanceKm() { return distanceKm; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }

    public double getDurationMin() { return durationMin; }
    public void setDurationMin(double durationMin) { this.durationMin = durationMin; }

    public double getTotalFare() { return totalFare; }
    public void setTotalFare(double totalFare) { this.totalFare = totalFare; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

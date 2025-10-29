
package com.example.ridefare.repository;

import com.example.ridefare.model.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride, Long> { }

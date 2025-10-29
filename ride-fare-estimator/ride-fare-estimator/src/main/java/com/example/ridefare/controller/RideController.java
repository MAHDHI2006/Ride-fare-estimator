
package com.example.ridefare.controller;

import com.example.ridefare.model.Ride;
import com.example.ridefare.repository.RideRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RideController {
    private final RideRepository rideRepository;

    public RideController(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    @GetMapping("/estimate")
    public String estimateForm(HttpSession session, Model model) {
        model.addAttribute("username", session.getAttribute("username"));
        return "estimate";
    }

    @PostMapping("/estimate")
    public String estimateResult(@RequestParam String vehicleType,
                                 @RequestParam double distanceKm,
                                 @RequestParam double durationMin,
                                 @RequestParam(required = false, defaultValue = "1.0") double surge,
                                 Model model) {

        // Fare calculation rules (you can tweak):
        // base fare per vehicle, plus per km, plus per min for time, plus surge multiplier
        double base = switch (vehicleType.toLowerCase()) {
            case "sedan" -> 50.0;
            case "suv" -> 80.0;
            case "bike" -> 30.0;
            case "auto" -> 25.0;
            default -> 40.0;
        };

        double perKm = switch (vehicleType.toLowerCase()) {
            case "sedan" -> 12.0;
            case "suv" -> 18.0;
            case "bike" -> 6.0;
            case "auto" -> 5.0;
            default -> 10.0;
        };

        double perMin = 0.5; // per minute charge for waiting/time

        double fare = base + (perKm * distanceKm) + (perMin * durationMin);
        fare = fare * surge;

        // Add small booking fee and rounding
        double bookingFee = 10.0;
        double total = Math.round((fare + bookingFee) * 100.0) / 100.0;

        // Save ride record
        Ride r = new Ride(vehicleType, distanceKm, durationMin, total);
        rideRepository.save(r);

        model.addAttribute("vehicleType", vehicleType);
        model.addAttribute("distanceKm", distanceKm);
        model.addAttribute("durationMin", durationMin);
        model.addAttribute("surge", surge);
        model.addAttribute("total", total);

        return "result";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("rides", rideRepository.findAll());
        return "history";
    }
}

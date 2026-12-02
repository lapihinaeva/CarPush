package org.example.vehicle.controller;

import jakarta.servlet.http.HttpSession;
import org.example.vehicle.dto.VehicleRequest;
import org.example.vehicle.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping("/vehicle/save")
    public String saveVehicle(VehicleRequest request, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/register";
        }

        vehicleService.saveOrUpdateVehicle(userId, request);
        return "redirect:/home";
    }
}
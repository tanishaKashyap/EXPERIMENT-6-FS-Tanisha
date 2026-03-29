package com.example.the_foundation.Controller;
import com.example.the_foundation.Entity.Vehicle;
import com.example.the_foundation.Service.VehicleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // POST: Add vehicle to a specific user
    @PostMapping("/user/{userId}")
    public Vehicle addVehicle(
            @PathVariable Long userId,
            @RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(userId, vehicle);
    }

    // GET: Find vehicle by registration number
    @GetMapping("/{registrationNo}")
    public Vehicle getVehicle(@PathVariable String registrationNo) {
        return vehicleService.getByRegistrationNo(registrationNo);
    }
}

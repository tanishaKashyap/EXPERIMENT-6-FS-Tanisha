package com.example.the_foundation.Service;
import com.example.the_foundation.Entity.User;
import com.example.the_foundation.Entity.Vehicle;
import com.example.the_foundation.Exception.UserNotFoundException;
import com.example.the_foundation.Exception.VehicleNotFoundException;
import com.example.the_foundation.Repository.UserRepository;
import com.example.the_foundation.Repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;

    public VehicleService(VehicleRepository vehicleRepository,
                          UserRepository userRepository) {
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
    }

    // Add vehicle to a specific user
    public Vehicle addVehicle(Long userId, Vehicle vehicle) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id: " + userId));

        vehicle.setUser(user);

        return vehicleRepository.save(vehicle);
    }

    // Find vehicle by registration number
    public Vehicle getByRegistrationNo(String registrationNo) {
        return vehicleRepository.findByRegistrationNo(registrationNo)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with registration: " + registrationNo));
    }
}
package com.SpotOn.service;

import com.SpotOn.model.User;
import com.SpotOn.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ParkingLotService parkingLotService;

    public long getTotalUsers() {
        return userRepository.count();
    }

    public long getTotalReservations() {
        // Placeholder - implement when reservation entity is created
        return 0;
    }

    public long getTodayReservations() {
        // Placeholder - implement when reservation entity is created
        return 0;
    }

    public double getTotalRevenue() {
        // Placeholder - implement when payment system is added
        return 0.0;
    }

    // New methods for parking lots
    public long getTotalParkingLots() {
        return parkingLotService.getAllParkingLots().size(); // Count all lots since no soft delete
    }

    public Long getTotalParkingCapacity() {
        return parkingLotService.getTotalCapacity(); // Now returns Long
    }

    public List<User> getRecentUsers() {
        return userRepository.findAll(PageRequest.of(0, 5)).getContent();
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

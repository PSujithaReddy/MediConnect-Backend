package com.mediconnect.backend.controller;

import com.mediconnect.backend.model.User;
import com.mediconnect.backend.repository.UserRepository;
import com.mediconnect.backend.repository.AppointmentRepository;
import com.mediconnect.backend.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    @Autowired private UserRepository userRepository;
    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private PrescriptionRepository prescriptionRepository;

    @PostMapping("/create-doctor")
    public ResponseEntity<?> createDoctor(@RequestBody User doctor) {
        if (userRepository.findByEmail(doctor.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Error: Email already exists!");
        }
        doctor.setRole("doctor");
        userRepository.save(doctor);
        return ResponseEntity.ok("Doctor created successfully!");
    }

    @GetMapping("/doctors")
    public ResponseEntity<?> getAllDoctors() {
        return ResponseEntity.ok(userRepository.findByRole("doctor"));
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getHospitalStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("doctors", (long) userRepository.findByRole("doctor").size());
        stats.put("patients", (long) userRepository.findByRole("patient").size());
        stats.put("appointments", appointmentRepository.count());
        stats.put("prescriptions", prescriptionRepository.count());
        return ResponseEntity.ok(stats);
    }

    // NEW ENDPOINT: Delete any user (Doctor or Patient)
    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.ok("User deleted successfully!");
    }
}

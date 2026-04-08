package com.mediconnect.backend.controller;

import com.mediconnect.backend.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pharmacist")
@CrossOrigin(origins = "http://localhost:5173")
public class PharmacistController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @GetMapping("/prescriptions")
    public ResponseEntity<?> getAllPrescriptions() {
        // The pharmacist needs to see EVERY prescription in the system
        return ResponseEntity.ok(prescriptionRepository.findAll());
    }
}

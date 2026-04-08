package com.mediconnect.backend.controller;

import com.mediconnect.backend.model.Prescription;
import com.mediconnect.backend.repository.AppointmentRepository;
import com.mediconnect.backend.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorController {

    @Autowired private AppointmentRepository appointmentRepository;
    @Autowired private PrescriptionRepository prescriptionRepository;

    @GetMapping("/appointments/{doctorId}")
    public ResponseEntity<?> getDoctorAppointments(@PathVariable Long doctorId) {
        return ResponseEntity.ok(appointmentRepository.findByDoctorId(doctorId));
    }

    @PostMapping("/prescription")
    public ResponseEntity<?> addPrescription(@RequestBody Prescription prescription) {
        prescriptionRepository.save(prescription);
        return ResponseEntity.ok("Prescription added successfully!");
    }
}

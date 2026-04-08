package com.mediconnect.backend.controller;

import com.mediconnect.backend.model.Appointment;
import com.mediconnect.backend.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patient")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @PostMapping("/book")
    public ResponseEntity<?> bookAppointment(@RequestBody Appointment appointment) {
        appointment.setStatus("Scheduled");
        appointmentRepository.save(appointment);
        return ResponseEntity.ok("Appointment booked successfully!");
    }

    @GetMapping("/appointments/{patientId}")
    public ResponseEntity<?> getPatientAppointments(@PathVariable Long patientId) {
        return ResponseEntity.ok(appointmentRepository.findByPatientId(patientId));
    }
}

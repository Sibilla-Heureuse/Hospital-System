package com.example.hospitalmanagementwithdto.controller;

import com.example.hospitalmanagementwithdto.dto.*;
import com.example.hospitalmanagementwithdto.model.*;
import com.example.hospitalmanagementwithdto.service.HospitalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Hospital", description = "Hospital Management Endpoints")
public class HospitalController {

    private final HospitalService service;

    public HospitalController(HospitalService service) {
        this.service = service;
    }

    // ── Doctors ──────────────────────────────────────
    @Operation(summary = "Add a new doctor")
    @PostMapping("/doctor")
    public DoctorDTO addDoctor(@RequestBody DoctorDTO dto) {
        return service.addDoctor(dto);
    }

    @Operation(summary = "Get all doctors")
    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors() {
        return service.getAllDoctors();
    }

    @Operation(summary = "Get doctor by ID")
    @GetMapping("/doctor/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return service.getDoctorById(id);
    }

    // ── Patients ─────────────────────────────────────
    @Operation(summary = "Add a new patient")
    @PostMapping("/patient")
    public PatientDTO addPatient(@RequestBody PatientDTO dto) {
        return service.addPatient(dto);
    }

    @Operation(summary = "Get all patients")
    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    // ── Appointments ──────────────────────────────────
    @Operation(summary = "Create an appointment")
    @PostMapping("/appointment")
    public void createAppointment(@RequestBody AppointmentDTO dto) {
        service.createAppointment(dto);
    }

    @Operation(summary = "Get all appointments")
    @GetMapping("/appointments")
    public List<Appointment> getAllAppointments() {
        return service.getAllAppointments();
    }

    @Operation(summary = "Update appointment status")
    @PutMapping("/appointment/{id}")
    public void update(@PathVariable Long id, @RequestParam String status) {
        service.updateAppointment(id, status);
    }

    // ── Medical Records ───────────────────────────────
    @Operation(summary = "Create a medical record")
    @PostMapping("/medical-record")
    public void createRecord(@RequestBody MedicalRecordDTO dto) {
        service.createMedicalRecord(dto);
    }

    @Operation(summary = "Get all medical records")
    @GetMapping("/medical-records")
    public List<MedicalRecord> getAllRecords() {
        return service.getAllRecords();
    }

    // ── Delete ────────────────────────────────────────
    @Operation(summary = "Delete a patient")
    @DeleteMapping("/patient/{id}")
    public void delete(@PathVariable Long id) {
        service.deletePatient(id);
    }
}
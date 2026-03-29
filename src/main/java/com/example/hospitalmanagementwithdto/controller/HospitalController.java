package com.example.hospitalmanagementwithdto.controller;

import com.example.hospitalmanagementwithdto.dto.*;
import com.example.hospitalmanagementwithdto.model.*;
import com.example.hospitalmanagementwithdto.service.HospitalService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HospitalController {

    private final HospitalService service;

    public HospitalController(HospitalService service) {
        this.service = service;
    }

    @PostMapping("/doctor")
    public DoctorDTO addDoctor(@RequestBody DoctorDTO dto) {
        return service.addDoctor(dto);
    }

    @PostMapping("/patient")
    public PatientDTO addPatient(@RequestBody PatientDTO dto) {
        return service.addPatient(dto);
    }

    @PostMapping("/appointment")
    public void createAppointment(@RequestBody AppointmentDTO dto) {
        service.createAppointment(dto);
    }

    @PostMapping("/medical-record")
    public void createRecord(@RequestBody MedicalRecordDTO dto) {
        service.createMedicalRecord(dto);
    }

    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors() {
        return service.getAllDoctors();
    }

    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @GetMapping("/appointments")
    public List<Appointment> getAllAppointments() {
        return service.getAllAppointments();
    }

    @GetMapping("/medical-records")
    public List<MedicalRecord> getAllRecords() {
        return service.getAllRecords();
    }

    @GetMapping("/doctor/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return service.getDoctorById(id);
    }

    @PutMapping("/appointment/{id}")
    public void update(@PathVariable Long id, @RequestParam String status) {
        service.updateAppointment(id, status);
    }

    @DeleteMapping("/patient/{id}")
    public void delete(@PathVariable Long id) {
        service.deletePatient(id);
    }
}
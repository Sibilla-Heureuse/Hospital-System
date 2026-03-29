package com.example.hospitalmanagementwithdto.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.example.hospitalmanagementwithdto.repository.*;
import com.example.hospitalmanagementwithdto.model.*;
import com.example.hospitalmanagementwithdto.dto.*;
import com.example.hospitalmanagementwithdto.mapper.HospitalMapper;
import com.example.hospitalmanagementwithdto.exception.*;

@Service
public class HospitalService {

    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;
    private final AppointmentRepository appointmentRepo;
    private final MedicalRecordRepository recordRepo;

    public HospitalService(DoctorRepository doctorRepo,
                           PatientRepository patientRepo,
                           AppointmentRepository appointmentRepo,
                           MedicalRecordRepository recordRepo) {
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
        this.appointmentRepo = appointmentRepo;
        this.recordRepo = recordRepo;
    }

    public DoctorDTO addDoctor(DoctorDTO dto) {

        if (dto.firstName == null || dto.firstName.isEmpty()) {
            throw new BadRequestException("First name is required");
        }

        Doctor d = HospitalMapper.toDoctor(dto);
        doctorRepo.save(d);

        return dto;
    }

    public PatientDTO addPatient(PatientDTO dto) {
        return dto;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    public List<MedicalRecord> getAllRecords() {
        return recordRepo.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
    }

    public void createAppointment(AppointmentDTO dto) {
        Appointment a = new Appointment();
        a.setDoctor(doctorRepo.findById(dto.doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found")));
        a.setPatient(patientRepo.findById(dto.patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found")));
        a.setAppointmentDate(dto.appointmentDate);
        a.setStatus("Scheduled");
        appointmentRepo.save(a);
    }

    public void createMedicalRecord(MedicalRecordDTO dto) {
        MedicalRecord r = new MedicalRecord();
        r.setDoctor(doctorRepo.findById(dto.doctorId).orElseThrow());
        r.setPatient(patientRepo.findById(dto.patientId).orElseThrow());
        r.setDiagnosis(dto.diagnosis);
        r.setTreatment(dto.treatment);
        recordRepo.save(r);
    }

    public void updateAppointment(Long id, String status) {
        Appointment a = appointmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
        a.setStatus(status);
        appointmentRepo.save(a);
    }

    public void deletePatient(Long id) {
        if (!patientRepo.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found");
        }
        patientRepo.deleteById(id);
    }
}
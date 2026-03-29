package com.example.hospitalmanagementwithdto.service;

import com.example.hospitalmanagementwithdto.dto.*;
import com.example.hospitalmanagementwithdto.exception.*;
import com.example.hospitalmanagementwithdto.mapper.HospitalMapper;
import com.example.hospitalmanagementwithdto.model.*;
import com.example.hospitalmanagementwithdto.repository.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.List;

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

    //DOCTOR METHODS

    @PreAuthorize("hasRole('ADMIN')")
    public DoctorDTO addDoctor(DoctorDTO dto) {
        if (dto.firstName == null || dto.firstName.isEmpty()) {
            throw new BadRequestException("First name is required");
        }
        Doctor d = HospitalMapper.toDoctor(dto);
        doctorRepo.save(d);
        return dto;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT')")
    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT')")
    public Doctor getDoctorById(Long id) {
        return doctorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
    }

    // PATIENT METHODS

    @PreAuthorize("hasRole('ADMIN')")
    public PatientDTO addPatient(PatientDTO dto) {
        return dto;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deletePatient(Long id) {
        if (!patientRepo.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found");
        }
        patientRepo.deleteById(id);
    }

    // APPOINTMENT METHODS

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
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

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT')")
    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public void updateAppointment(Long id, String status) {
        Appointment a = appointmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
        a.setStatus(status);
        appointmentRepo.save(a);
    }

    // MEDICAL RECORD METHODS

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public void createMedicalRecord(MedicalRecordDTO dto) {
        MedicalRecord r = new MedicalRecord();
        r.setDoctor(doctorRepo.findById(dto.doctorId).orElseThrow());
        r.setPatient(patientRepo.findById(dto.patientId).orElseThrow());
        r.setDiagnosis(dto.diagnosis);
        r.setTreatment(dto.treatment);
        recordRepo.save(r);
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public List<MedicalRecord> getAllRecords() {
        return recordRepo.findAll();
    }
}
//comments for clarity (just)
package com.example.hospitalmanagementwithdto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hospitalmanagementwithdto.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {}
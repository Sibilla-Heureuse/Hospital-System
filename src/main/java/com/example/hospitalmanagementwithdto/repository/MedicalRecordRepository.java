package com.example.hospitalmanagementwithdto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hospitalmanagementwithdto.model.MedicalRecord;

public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {}
package com.example.hospitalmanagementwithdto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hospitalmanagementwithdto.model.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {}
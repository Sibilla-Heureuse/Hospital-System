package com.example.hospitalmanagementwithdto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hospitalmanagementwithdto.model.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {}
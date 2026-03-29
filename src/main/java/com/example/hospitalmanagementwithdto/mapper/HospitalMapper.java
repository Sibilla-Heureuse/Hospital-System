package com.example.hospitalmanagementwithdto.mapper;

import com.example.hospitalmanagementwithdto.model.*;
import com.example.hospitalmanagementwithdto.dto.*;

public class HospitalMapper {

    public static Doctor toDoctor(DoctorDTO dto) {
        Doctor d = new Doctor();
        d.setId(dto.id);
        d.setFirstName(dto.firstName);
        d.setLastName(dto.lastName);
        d.setSpecialty(dto.specialty);
        return d;
    }

    public static Patient toPatient(PatientDTO dto) {
        Patient p = new Patient();
        p.setId(dto.id);
        p.setFirstName(dto.firstName);
        p.setLastName(dto.lastName);
        p.setGender(dto.gender);
        return p;
    }
}
package com.example.doctor.service;

import com.example.doctor.DTO.DoctorDTO;
import com.example.doctor.enums.Specialization;

import java.util.List;

public interface DoctorService {
    List<DoctorDTO> getAllDoctors();
    DoctorDTO getDoctorById(Long id);
    DoctorDTO createDoctor(DoctorDTO doctorDTO);
    DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO);
    void deleteDoctor(Long id);
    List<DoctorDTO> findBySpecialization(Specialization specialization);
    List<DoctorDTO> getAvailableDoctors();
    DoctorDTO login(String email, String password);
}
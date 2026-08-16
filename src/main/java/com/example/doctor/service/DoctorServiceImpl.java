package com.example.doctor.service;

import com.example.doctor.DTO.DoctorDTO;
import com.example.doctor.entity.Doctor;
import com.example.doctor.enums.Specialization;
import com.example.doctor.exception.ResourceNotFoundException;
import com.example.doctor.repository.DoctorRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    private DoctorDTO mapToDTO(Doctor doctor) {
        DoctorDTO dto = new DoctorDTO();
        dto.setId(doctor.getId());
        dto.setFullName(doctor.getFullName());
        dto.setEmail(doctor.getEmail());
        dto.setPhoneNumber(doctor.getPhoneNumber());
        dto.setSpecialization(doctor.getSpecialization());
        dto.setExperienceYears(doctor.getExperienceYears());
        dto.setHospitalName(doctor.getHospitalName());
        dto.setAvailable(doctor.isAvailable());
        dto.setPassword(doctor.getPassword());
        return dto;
    }

    private Doctor mapTOEntity(DoctorDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setFullName(dto.getFullName());
        doctor.setEmail(dto.getEmail());
        doctor.setPhoneNumber(dto.getPhoneNumber());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setExperienceYears(dto.getExperienceYears());
        doctor.setHospitalName(dto.getHospitalName());
        doctor.setAvailable(dto.isAvailable());
        doctor.setPassword(dto.getPassword());
        return doctor;
    }

    @Override
    public List<DoctorDTO> getAllDoctors() {
        return doctorRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public DoctorDTO getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        return mapToDTO(doctor);
    }

    @Override
    public DoctorDTO createDoctor(DoctorDTO doctorDTO) {
        Doctor doctor = mapTOEntity(doctorDTO);
        Doctor saved = doctorRepository.save(doctor);
        return mapToDTO(saved);
    }

    @Override
    public DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO) {
        Doctor existing = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        existing.setEmail(doctorDTO.getEmail());
        existing.setPhoneNumber(doctorDTO.getPhoneNumber());
        existing.setFullName(doctorDTO.getFullName());
        existing.setSpecialization(doctorDTO.getSpecialization());
        existing.setExperienceYears(doctorDTO.getExperienceYears());
        existing.setHospitalName(doctorDTO.getHospitalName());
        existing.setAvailable(doctorDTO.isAvailable());
        existing.setPassword(doctorDTO.getPassword());
        return mapToDTO(doctorRepository.save(existing));
    }

    @Override
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        doctorRepository.delete(doctor);
    }

    @Override
    public List<DoctorDTO> findBySpecialization(Specialization specialization) {
        return doctorRepository.findDoctorsBySpecialization(specialization.name())
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<DoctorDTO> getAvailableDoctors() {
        return doctorRepository.findAvailableDoctors()
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public DoctorDTO login(String email, String password) {
        Doctor doctor = doctorRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with email: " + email));

        if (!doctor.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return mapToDTO(doctor);
    }
}
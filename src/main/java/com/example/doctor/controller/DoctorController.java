package com.example.doctor.controller;

import com.example.doctor.DTO.DoctorDTO;
import com.example.doctor.DTO.DoctorLoginDTO;
import com.example.doctor.enums.Specialization;
import com.example.doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins="http://localhost:4200")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/getAllDoctors")
    public List<DoctorDTO> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/getDoctorById/{id}")
    public ResponseEntity<DoctorDTO> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PostMapping("/addDoctor")
    public DoctorDTO createDoctor(@RequestBody DoctorDTO doctorDTO) {
        return doctorService.createDoctor(doctorDTO);
    }

    @PutMapping("/updateDoctorById/{id}")
    public ResponseEntity<DoctorDTO> updateDoctor(@PathVariable Long id, @RequestBody DoctorDTO doctorDTO) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, doctorDTO));
    }

    @DeleteMapping("/DeleteById/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/specialization/{specialization}")
    public List<DoctorDTO> getDoctorBySpecialization(@PathVariable Specialization specialization) {
        return doctorService.findBySpecialization(specialization);
    }

    @GetMapping("/available")
    public List<DoctorDTO> getAvailableDoctors() {
        return doctorService.getAvailableDoctors();
    }

    @PostMapping("/login")
    public ResponseEntity<DoctorDTO> login(@RequestBody DoctorLoginDTO loginDTO) {
        DoctorDTO doctor = doctorService.login(loginDTO.getEmail(), loginDTO.getPassword());
        return ResponseEntity.ok(doctor);
    }
}
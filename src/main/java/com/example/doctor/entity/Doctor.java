package com.example.doctor.entity;

import com.example.doctor.enums.Specialization;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String email;
    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "specialization")
    private Specialization specialization;

    private int experienceYears;
    private String hospitalName;
    private boolean available;

    @Column(nullable = false)
    private String password;

    // Constructors, Getters, Setters

    public Doctor() {}

    public Doctor(Long id, String fullName, String email, String phoneNumber, Specialization specialization,
                  int experienceYears, String hospitalName, boolean available, String password) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.hospitalName = hospitalName;
        this.available = available;
        this.password = password;
    }


}
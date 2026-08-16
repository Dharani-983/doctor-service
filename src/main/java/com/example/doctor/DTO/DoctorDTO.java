package com.example.doctor.DTO;

import com.example.doctor.enums.Specialization;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Specialization specialization;
    private int experienceYears;
    private String hospitalName;
    private boolean available;
    private String password;
}
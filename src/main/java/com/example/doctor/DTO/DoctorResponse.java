package com.example.doctor.DTO;

import com.example.doctor.enums.Specialization;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponse {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Specialization specialization;
    private int experienceYears;
    private String hospitalName;
    private boolean available;
}

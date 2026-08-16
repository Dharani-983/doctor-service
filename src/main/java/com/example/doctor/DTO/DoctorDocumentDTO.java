package com.example.doctor.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDocumentDTO {
    private Long id;
    private Long patientId;
    private String originalFilename;
    private Long size;
    private String contentType;
    private Instant uploadedAt;
}

package com.example.doctor.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.Instant;
@Entity
@Table(name = "doctor_documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long patientId;
    // keep a simple doctorId reference (no enforced FK to match your existing code style)
    @Column(name = "doctor_id", nullable = false)
    private Long doctorId;
    @Column(name = "original_filename", nullable = false)
    private String originalFilename;
    @Column(name = "stored_filename", nullable = false)
    private String storedFilename;
    @Column(name = "content_type")
    private String contentType;
    @Column(name = "size_bytes")
    private Long size;
    // stored path relative to app.upload.dir
    @Column(name = "relative_path")
    private String path;
    @Column(name = "uploaded_at")
    private Instant uploadedAt;
}

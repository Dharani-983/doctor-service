package com.example.doctor.repository;

import com.example.doctor.entity.DoctorDocument;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DoctorDocumentRepository extends JpaRepository<DoctorDocument, Long> {
    List<DoctorDocument> findByDoctorId(Long doctorId);
    Optional<DoctorDocument> findByIdAndDoctorId(Long id, Long doctorId);
    List<DoctorDocument> findByPatientId(Long patientId);
}

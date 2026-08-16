package com.example.doctor.service;

import com.example.doctor.entity.DoctorDocument;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface DoctorDocumentService {
    DoctorDocument store(Long doctorId, Long patientId, MultipartFile file) throws IOException;
    List<DoctorDocument> listByPatient(Long doctorId);
    List<DoctorDocument> listByPatientDocument(Long patientId);
    Optional<Resource> loadAsResource(Long doctorId, Long docId);
    Optional<DoctorDocument> findByIdAndDoctorId(Long docId, Long doctorId);
    boolean delete(Long doctorId, Long docId);

}

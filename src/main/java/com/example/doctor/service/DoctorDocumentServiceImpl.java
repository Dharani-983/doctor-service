package com.example.doctor.service;

import com.example.doctor.entity.DoctorDocument;
import com.example.doctor.repository.DoctorDocumentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DoctorDocumentServiceImpl implements DoctorDocumentService {

    private final Path rootLocation;
    private final DoctorDocumentRepository repository;

    public DoctorDocumentServiceImpl(@Value("${app.upload.dir}") String uploadDir,
                                     DoctorDocumentRepository repository) throws IOException {
        this.rootLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.repository = repository;
        Files.createDirectories(rootLocation);
    }

    @Override
    @Transactional
    public DoctorDocument store(Long doctorId, Long patientId, MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty or not provided");
        }

        Path doctorDir = rootLocation.resolve("doctors").resolve(String.valueOf(doctorId));
        Files.createDirectories(doctorDir);

        String original = Path.of(file.getOriginalFilename()).getFileName().toString();
        String extension = "";
        int i = original.lastIndexOf('.');
        if (i > 0) extension = original.substring(i);

        String storedFilename = UUID.randomUUID().toString() + extension;
        Path target = doctorDir.resolve(storedFilename);

        try {
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new IOException("Failed to store file " + original, e);
        }

        DoctorDocument doc = new DoctorDocument();
        doc.setPatientId(patientId);
        doc.setDoctorId(doctorId);
        doc.setOriginalFilename(original);
        doc.setStoredFilename(storedFilename);
        doc.setContentType(file.getContentType());
        doc.setSize(file.getSize());
        doc.setPath(rootLocation.relativize(target).toString());
        doc.setUploadedAt(Instant.now());

        return repository.save(doc);
    }

    @Override
    public List<DoctorDocument> listByPatient(Long doctorId) {
        return repository.findByDoctorId(doctorId);
    }

    @Override
    public List<DoctorDocument> listByPatientDocument(Long patientId){
        return repository.findByPatientId(patientId);
    }

    @Override
    public Optional<Resource> loadAsResource(Long doctorId, Long docId) {
        Optional<DoctorDocument> maybe = repository.findByIdAndDoctorId(docId, doctorId);
        if (maybe.isEmpty()) return Optional.empty();
        DoctorDocument doc = maybe.get();
        Path filePath = rootLocation.resolve(doc.getPath()).normalize();
        FileSystemResource resource = new FileSystemResource(filePath);
        if (!resource.exists() || !resource.isReadable()) return Optional.empty();
        return Optional.of(resource);
    }

    @Override
    public Optional<DoctorDocument> findByIdAndDoctorId(Long docId, Long doctorId) {
        return repository.findByIdAndDoctorId(docId, doctorId);
    }

    @Override
    @Transactional
    public boolean delete(Long doctorId, Long docId) {
        Optional<DoctorDocument> maybe = repository.findByIdAndDoctorId(docId, doctorId);
        if (maybe.isEmpty()) return false;
        DoctorDocument doc = maybe.get();
        Path filePath = rootLocation.resolve(doc.getPath()).normalize();
        try {
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            // optional: log error
        }
        repository.delete(doc);
        return true;
    }
}

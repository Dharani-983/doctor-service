package com.example.doctor.controller;

import com.example.doctor.DTO.DoctorDocumentDTO;
import com.example.doctor.entity.DoctorDocument;
import com.example.doctor.service.DoctorDocumentService;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "http://localhost:4200")
public class DoctorDocumentController {

    private final DoctorDocumentService docService;

    public DoctorDocumentController(DoctorDocumentService docService) {
        this.docService = docService;
    }

    @PostMapping("/{doctorId}/documents")
    public ResponseEntity<?> upload(@PathVariable Long doctorId,
                                    @RequestParam    Long patientId,
                                    @RequestParam("file") MultipartFile file) {
        try {
            DoctorDocument saved = docService.store(doctorId,patientId, file);
            DoctorDocumentDTO dto = new DoctorDocumentDTO(
                    saved.getId(),
                    saved.getPatientId(),
                    saved.getOriginalFilename(),
                    saved.getSize(),
                    saved.getContentType(),
                    saved.getUploadedAt()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(dto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Could not upload file: " + ex.getMessage());
        }
    }

    @GetMapping("/patient/{patientId}/documents")
    public ResponseEntity<List<DoctorDocumentDTO>> listByPatient(
            @PathVariable("patientId") Long patientId) {

        List<DoctorDocumentDTO> list = docService.listByPatientDocument(patientId)
                .stream()
                .map(d -> new DoctorDocumentDTO(
                        d.getId(),
                        d.getPatientId(),
                        d.getOriginalFilename(),
                        d.getSize(),
                        d.getContentType(),
                        d.getUploadedAt()
                ))
                .toList();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{doctorId}/documents")
    public ResponseEntity<List<DoctorDocumentDTO>> list(@PathVariable Long doctorId) {
        List<DoctorDocumentDTO> list = docService.listByPatient(doctorId).stream()
                .map(d -> new DoctorDocumentDTO(d.getId(),
                        d.getPatientId(),
                        d.getOriginalFilename(),
                        d.getSize(),
                        d.getContentType(),
                        d.getUploadedAt()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{doctorId}/documents/{docId}/download")
    public ResponseEntity<Resource> download(@PathVariable Long doctorId, @PathVariable Long docId) {
        var maybeDoc = docService.findByIdAndDoctorId(docId, doctorId);
        if (maybeDoc.isEmpty()) return ResponseEntity.notFound().build();
        DoctorDocument meta = maybeDoc.get();

        return docService.loadAsResource(doctorId, docId).map(resource -> {
            String contentType = meta.getContentType() != null ? meta.getContentType() : "application/octet-stream";
            String originalFilename = meta.getOriginalFilename() != null ? meta.getOriginalFilename() :
                    resource.getFilename();

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + originalFilename + "\"")
                    .body(resource);
        }).orElseGet(() -> ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build());
    }

    @DeleteMapping("/{doctorId}/documents/{docId}")
    public ResponseEntity<?> delete(@PathVariable Long doctorId, @PathVariable Long docId) {
        boolean ok = docService.delete(doctorId, docId);
        if (ok) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }
}

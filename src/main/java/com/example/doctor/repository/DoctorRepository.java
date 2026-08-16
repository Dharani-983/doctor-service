package com.example.doctor.repository;

import com.example.doctor.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query(value = "select * from doctor where specialization = :specialization", nativeQuery = true)
    List<Doctor> findDoctorsBySpecialization(@Param("specialization") String specialization);

    @Query(value = "select * from doctor where available = true", nativeQuery = true)
    List<Doctor> findAvailableDoctors();

    @Query(value = "select specialization, count(*) from doctor group by specialization", nativeQuery = true)
    List<Object[]> countDoctorsBySpecialization();

    Optional<Doctor> findByEmail(String email);
}
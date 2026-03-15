package com.recyclexbackend.repository;

import com.recyclexbackend.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    List<Patient> findByIsDeletedFalse();
    Optional<Patient> findByPatientIdAndIsDeletedFalse(Long id);
    boolean existsByNameAndDobAndPhone(String name, java.time.LocalDate dob, String phone);
}

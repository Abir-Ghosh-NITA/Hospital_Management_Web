package com.project.Hospital_Management_Web.repository;

import com.project.Hospital_Management_Web.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}

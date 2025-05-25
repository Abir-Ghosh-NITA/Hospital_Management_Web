package com.project.Hospital_Management_Web.repository;

import com.project.Hospital_Management_Web.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}

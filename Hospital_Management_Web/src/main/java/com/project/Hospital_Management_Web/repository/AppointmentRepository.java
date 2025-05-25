package com.project.Hospital_Management_Web.repository;

import com.project.Hospital_Management_Web.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}

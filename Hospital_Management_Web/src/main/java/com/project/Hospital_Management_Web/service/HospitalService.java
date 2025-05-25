package com.project.Hospital_Management_Web.service;

import com.project.Hospital_Management_Web.entity.Appointment;
import com.project.Hospital_Management_Web.entity.Doctor;
import com.project.Hospital_Management_Web.entity.Patient;
import com.project.Hospital_Management_Web.repository.AppointmentRepository;
import com.project.Hospital_Management_Web.repository.DoctorRepository;
import com.project.Hospital_Management_Web.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HospitalService {

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private AppointmentRepository appointmentRepo;

    // === Patient Methods ===
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }
    public Patient updatePatient(Long id, Patient patient) {
        patientRepo.save(patient);
        return patient;
    }

    public void deletePatient(Long id) {
        patientRepo.deleteById(id);
    }
    public Optional<Patient> getPatientById(Long id) {
        return patientRepo.findById(id);
    }
    public Patient savePatient(Patient patient) {
        return patientRepo.save(patient);
    }

    // === Doctor Methods ===
    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepo.save(doctor);
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepo.findById(id);
    }
    public Doctor updateDoctor(Long id, Doctor doctor) {
        doctorRepo.save(doctor);
        return doctor;
    }

    public void deleteDoctor(long id) {
        doctorRepo.deleteById(id);
    }
    // === Appointment Methods ===
    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    public Appointment saveAppointment(Appointment appointment) {
        return appointmentRepo.save(appointment);
    }

    public Appointment updateAppointment(Long id, Appointment appointment) {
        appointmentRepo.save(appointment);
        return appointment;
    }

    public void deleteAppointment(Long id) {
        appointmentRepo.deleteById(id);
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepo.findById(id);
    }
}

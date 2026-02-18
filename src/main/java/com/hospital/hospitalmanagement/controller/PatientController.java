package com.hospital.hospitalmanagement.controller;

import com.hospital.hospitalmanagement.entity.patient;
import com.hospital.hospitalmanagement.respository.PatientRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository patientRepository;

    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping
    public List<patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @PostMapping
    public patient addPatient(@RequestBody patient patient) {
        return patientRepository.save(patient);
    }
}

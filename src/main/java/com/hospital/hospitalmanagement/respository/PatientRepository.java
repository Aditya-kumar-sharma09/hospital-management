package com.hospital.hospitalmanagement.respository;

import com.hospital.hospitalmanagement.entity.patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<patient, Long> {
}

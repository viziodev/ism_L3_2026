package com.ism.repository;

import java.util.List;
import java.util.Optional;

import com.ism.entity.Patient;

public interface PatientRepository {
    int insert(Patient patient);
    Optional<Patient> findByTel(String tel);
    List<Patient> findAll(); 
}

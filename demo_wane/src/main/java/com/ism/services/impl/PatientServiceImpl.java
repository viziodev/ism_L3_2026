package com.ism.services.impl;

import java.util.Optional;

import com.ism.entity.Patient;
import com.ism.repository.PatientRepository;
import com.ism.services.PatientService;



public class PatientServiceImpl implements PatientService{
     private PatientRepository patientRepository;


     public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
      }
     
    public Optional<Patient> getPatientByTel(String tel) {
        return patientRepository.findByTel(tel);
    }

    
}

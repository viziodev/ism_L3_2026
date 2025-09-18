package com.ism.services;

import java.util.Optional;

import com.ism.entity.Patient;

public interface PatientService {


         Optional<Patient> getPatientByTel(String tel);
}

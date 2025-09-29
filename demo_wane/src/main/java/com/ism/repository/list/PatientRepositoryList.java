package com.ism.repository.list;

import java.util.List;
import java.util.Optional;

import com.ism.data.DataList;
import com.ism.entity.Patient;
import com.ism.repository.PatientRepository;

public class PatientRepositoryList implements PatientRepository {

   private static  PatientRepositoryList instance=null;
  public static PatientRepositoryList getInstance() {
    if (instance==null) {
        instance=new PatientRepositoryList();
    }
     return instance;
}

  @Override
  public int insert(Patient patient) {
     patient.setId(++DataList.patientId);
     DataList.patients.add(patient);
    return DataList.patientId;
  }

  @Override
  public Optional<Patient> findByTel(String tel) {
    return DataList.patients.stream()
             .filter(patient->patient.getTel().equals(tel))
             .findFirst();
  }

  @Override
  public List<Patient> findAll() {
         return DataList.patients;
  }

  

  
  
}

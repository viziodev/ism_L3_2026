package com.ism.repository.json;

import java.util.List;
import java.util.Optional;

import com.ism.entity.Patient;
import com.ism.repository.PatientRepository;

public class PatientRepositoryJson implements PatientRepository{

  @Override
  public int insert(Patient patient) {
      //Code to insert patient in json file
        return 0;
  }

  @Override
  public Optional<Patient> findByTel(String tel) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findByTel'");
  }

  @Override
  public List<Patient> findAll() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'findAll'");
  }

 
    
}

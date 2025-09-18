package com.ism.services.impl;

import java.util.List;


import com.ism.entity.Demande;
import com.ism.entity.StatutDemandeEnum;
import com.ism.repository.DemandeRepository;
import com.ism.repository.PatientRepository;
import com.ism.services.DemandeService;

public class DemandeServiceImpl implements DemandeService {
    
    private DemandeRepository demandeRepository;
    private PatientRepository patientRepository;
    public DemandeServiceImpl(DemandeRepository demandeRepository, PatientRepository patientRepository) {
        this.demandeRepository = demandeRepository;
        this.patientRepository = patientRepository;
    }
    @Override
    public boolean createDemande(Demande demande) {
        if (demande.getPatient().getId() == 0) {
            patientRepository.insert(demande.getPatient()); 
        }
        int result = demandeRepository.insert(demande);
        return result > 0;
    }
    @Override
    public List<Demande> listDemande(StatutDemandeEnum statut) {
          if (statut==StatutDemandeEnum.ALL) {
            return demandeRepository.findAll();
        }  
        return demandeRepository.selectByStatut(statut);
    }
    
    
}

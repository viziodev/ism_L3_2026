package com.ism.services;

import java.util.List;

import com.ism.entity.Demande;
import com.ism.entity.StatutDemandeEnum;


public interface DemandeService {
         boolean createDemande(Demande demande);
         List<Demande> listDemande(StatutDemandeEnum statut);
}

package com.ism.repository;

import java.util.List;

import com.ism.entity.Demande;
import com.ism.entity.StatutDemandeEnum;

public interface DemandeRepository {
     public int insert(Demande demande) ;
     public List<Demande> selectByStatut(StatutDemandeEnum statut) ;
     public List<Demande> findAll();
     
       
}

package com.ism.repository.list;


import java.util.List;

import com.ism.data.DataList;
import com.ism.entity.Demande;
import com.ism.entity.StatutDemandeEnum;
import com.ism.repository.DemandeRepository;


public class DemandeRepositoryList implements DemandeRepository {

 private static  DemandeRepositoryList instance=null;
  public static DemandeRepositoryList getInstance() {
    if (instance==null) {
        instance=new DemandeRepositoryList();
    }
     return instance;
}

  private  DemandeRepositoryList(){
   
  }
  
  @Override
  public int insert(Demande demande) {
    demande.setId(++DataList.demandeId);
    DataList.demandes.add(demande);
    return DataList.demandeId;
  }

    @Override
    public List<Demande> selectByStatut(StatutDemandeEnum statut) {
     
           return DataList.demandes.stream()
                        .filter(demande->demande.getStatut()==statut)
                        .toList();
  }

    @Override
    public List<Demande> findAll() {
        return DataList.demandes;
    }
}

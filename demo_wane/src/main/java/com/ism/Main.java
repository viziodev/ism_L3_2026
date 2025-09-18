package com.ism;

import com.ism.config.factory.EntityEnum;
import com.ism.config.factory.ServiceFactory;
import com.ism.entity.Demande;
import com.ism.services.DemandeService;
import com.ism.services.PatientService;
import com.ism.views.PatientView;


public class Main {
    public static void main(String[] args) {
    
         PatientService patientService=(PatientService)ServiceFactory.getService(EntityEnum.PATIENT);
         DemandeService demandeService=(DemandeService)ServiceFactory.getService(EntityEnum.DEMANDE);
         int choix;
        do {
            choix=PatientView.menu();
            switch (choix) {
                case 1:
                    String tel=PatientView.saisieTel();
                    var patientOptional=patientService.getPatientByTel(tel);
                    Demande demande=PatientView.saisieDemande(patientOptional, tel);
                     if(demandeService.createDemande(demande)){
                        System.out.println("Demande créée avec succès");
                     }else{ 
                       System.out.println("Erreur lors de la création de la demande");
                     }
                    break;
                case 2:
                    var statutDemande= PatientView.saisieStatut();
                    var demandes=demandeService.listDemande(statutDemande);
                    PatientView.afficheDemandes(demandes);
                    break;                  
        } 
    }while (choix != 3);

}
}
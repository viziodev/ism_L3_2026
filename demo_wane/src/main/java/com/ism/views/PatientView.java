package com.ism.views;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import com.ism.entity.Demande;
import com.ism.entity.Patient;
import com.ism.entity.StatutDemandeEnum;

public final class PatientView {
    private PatientView() {
    }

    private  static Scanner scanner=new Scanner(System.in);

   public static int menu() {
        System.out.println("1- Creer une demande");
        System.out.println("2- Lister les demandes par statut");
        System.out.println("3- Quitter");
        System.out.print("Votre choix : ");
        return scanner.nextInt();
    }

    private  static  Patient saisiePatient (String tel) {
        Patient patient=new Patient();
        System.out.print("Nom du patient: ");
        patient.setName(scanner.next());
        patient.setTel(tel);
        return patient;
    } 
    
    public static Demande  saisieDemande (Optional<Patient> patientOptional, String tel) {
  
            Demande demande=new Demande();
            System.out.print("Date de la demande: ");
            demande.setDate(java.time.LocalDate.parse(scanner.next()));
            System.out.print("Num de la demande: ");
            demande.setNum(scanner.next());
            demande.setStatut(StatutDemandeEnum.EN_ATTENTE);
            
            if (patientOptional.isPresent()) {
                demande.setPatient(patientOptional.get());
            } else {
                Patient patient=saisiePatient(tel);
                demande.setPatient(patient);
            }
            return demande;
         
    }

    public static void afficheDemandes (List<Demande> demandes) {
        if (demandes.isEmpty()) {
            System.out.println("Aucune demande trouvee");
            return;
            
        }else{ 
            System.out.println("---- Patient ----");
            affichePatient(demandes.get(0).getPatient());
            System.out.println("---- Liste des demandes ----");
            for (Demande demande : demandes) {
            System.out.println("Id: "+demande.getId());
            System.out.println("Num: "+demande.getNum());
            System.out.println("Date: "+demande.getDate());
            System.out.println("Statut: "+demande.getStatut());
           
        }
        }
        
    }

   

    public static void affichePatient (Patient patient) {
        System.out.println("Id: "+patient.getId());
        System.out.println("Nom: "+patient.getName());
        System.out.println("Telephone: "+patient.getTel());
        System.out.println("-------------------");
    }
    public static String saisieTel () {
         System.out.print("Telephone du patient: ");
         return scanner.next();
    }
    public static  StatutDemandeEnum saisieStatut () {
        System.out.println("1- ALL");
        System.out.println("2- EN_ATTENTE");
        System.out.println("3- VALIDEE");
        System.out.println("4- ANNULEE");
        System.out.print("Votre choix : ");
        int choix=scanner.nextInt();
        return switch (choix) {
            case 1 -> StatutDemandeEnum.ALL;
            case 2 -> StatutDemandeEnum.EN_ATTENTE;
            case 3 -> StatutDemandeEnum.EN_ATTENTE;
            case 4 -> StatutDemandeEnum.ANNULEE;
            default -> StatutDemandeEnum.ALL;
        };
    }


    
}

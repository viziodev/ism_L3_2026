package com.ism.entity;

import java.time.LocalDate;

public class Demande {
     private int id;
     private String num;
     private LocalDate date;

     //Relation ==> Propriete Navigationnelle
     private StatutDemandeEnum statut;
     private Patient patient;

    
     public StatutDemandeEnum getStatut() {
        return statut;
    }
     public void setStatut(StatutDemandeEnum statut) {
         this.statut = statut;
     }
     public int getId() {
         return id;
     }
     public void setId(int id) {
         this.id = id;
     }
     public String getNum() {
         return num;
     }
     public void setNum(String num) {
         this.num = num;
     }
     public LocalDate getDate() {
         return date;
     }
     public void setDate(LocalDate date) {
         this.date = date;
     }
     public Patient getPatient() {
         return patient;
     }
     public void setPatient(Patient patient) {
         this.patient = patient;
     }

}

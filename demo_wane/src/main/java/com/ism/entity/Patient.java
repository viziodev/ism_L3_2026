package com.ism.entity;

import java.util.ArrayList;
import java.util.List;

public class Patient {
      private int id;
      private String name;
      private String tel;
      private List<Demande> demandes = new ArrayList<>();
        public Patient() {
    }
        public Patient(int id) {
        this.id = id;
    }
        public List<Demande> getDemandes() {
            return demandes;
        }
        public void addDemande(Demande demande) {
            this.demandes.add(demande);
        }



      public int getId() {
          return id;
      }
      public void setId(int id) {
          this.id = id;
      }
      public String getName() {
          return name;
      }
      public void setName(String name) {
          this.name = name;
      }
      public String getTel() {
          return tel;
      }
      public void setTel(String tel) {
          this.tel = tel;
      }
}

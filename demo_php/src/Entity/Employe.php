<?php 
namespace App\Entity;
class Employe{
     private string $nom;
     private string $prenom;
     private SpecialiteEnum $specialite;
     private Departement $departement;

     public function __construct(){
          
     }

        public function getNom():string{
            return $this->nom;
        }
        public function setNom(string $nom):void{
            $this->nom = $nom;
        }
        public function getPrenom():string{
            return $this->prenom;
        }
        public function setPrenom(string $prenom):void{
            $this->prenom = $prenom;
        }
        public function getSpecialite():SpecialiteEnum{
            return $this->specialite;
        }
        public function setSpecialite(SpecialiteEnum $specialite):void{
            $this->specialite = $specialite;
        }
        public function getDepartement():Departement{
            return $this->departement;
        }
        public function setDepartement(Departement $departement):void{
            $this->departement = $departement;
        }

        public function __toString():string{
            return "Nom: ".$this->nom." Prenom: ".$this->prenom." Specialite: ".$this->specialite->value;
        }






}
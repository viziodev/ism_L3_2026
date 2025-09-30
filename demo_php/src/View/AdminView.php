<?php 
namespace App\View;

use App\Entity\Employe;
use App\Entity\SpecialiteEnum;

class AdminView {
    public static function affiche(array $datas): void {
        echo "Liste des départements :\n";
        foreach ($datas as $data) {
            echo $data . "\n";
        }
    }
    public static function saisieEmploye(array $departements): Employe {
        $employe = new Employe();
        echo "Saisie d'un employé :\n";
        echo "Nom : ";
        $employe->setNom(trim(fgets(STDIN)));
        echo "Prénom : ";
        $employe->setPrenom(trim(fgets(STDIN)));
        echo "Département : ";
        
        foreach ($departements as $index => $departement) {
            echo ($departement->getId()) . ". " . $departement->getName() . "\n";
        }
        $choix = (int)trim(fgets(STDIN));
        if ($choix < 1 || $choix > count($departements)) {
            throw new \Exception("Choix de département invalide.");
        }
        $employe->setDepartement($departements[$choix - 1]);
        //Specialite 
        echo "Spécialité : ";
        foreach (SpecialiteEnum::cases() as $spec) {
              echo $spec->name . "\n";
        }
        echo "Votre choix : ";
        $specilaite = trim(fgets(STDIN));
        $employe->setSpecialite(SpecialiteEnum::from($specilaite));
       
        
        return $employe;
    }
  
}
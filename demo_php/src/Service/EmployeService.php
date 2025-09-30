<?php 
namespace App\Service;
use App\Entity\Employe;
interface EmployeService{
    public function ajouterEmploye(Employe $employe):void;
    public function listerEmployes():array;
    public function listerEmployesParDepart(string $departementName):array;

}
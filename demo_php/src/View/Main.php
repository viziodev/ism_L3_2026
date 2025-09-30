<?php 
namespace App\View;

use App\Repository\Impl\Memory\DepartementRepositoryImpl;
use App\Repository\Impl\Memory\EmployeRepositoryImpl;
use App\Service\Impl\DepartementServiceImpl;
use App\Service\Impl\EmployeServiceImpl;
class Main{
    public static function main():void{
        //Repository
          
            $employeRepository = new EmployeRepositoryImpl();
            $departementRepository = new DepartementRepositoryImpl();
        //Service
            $employeService = new EmployeServiceImpl($employeRepository);
            $departementService = new DepartementServiceImpl($departementRepository);
        $choice = -1;
       do{
        echo "Menu : \n";
        echo "1. Ajouter un employé \n";
        echo "2. Lister les employés \n";
        echo "3. Lister les employés par département \n";
        echo "4. Quitter \n";
        echo "Votre choix : ";
        fscanf(STDIN,"%d\n",$choice);
        switch($choice){
            case 1:
                //Ajouter un employé
                    $departements = $departementService->listerDepartements();
              
                    $employe = AdminView::saisieEmploye($departements);
                    $employeService->ajouterEmploye($employe);
                    echo "Employé ajouté avec succès.\n";
                break;
            case 2:
                //Lister les employés
                    $employes = $employeService->listerEmployes();
                    AdminView::affiche($employes);
                break;
            case 3:
                //Lister les employés par département
                    echo "Entrez le nom du département : ";
                    $departementName = trim(fgets(STDIN));
                    $employesByDepart = $employeService->listerEmployesParDepart($departementName);
                    AdminView::affiche($employesByDepart);
                break;
            case 4:
               
                echo "Au revoir ! \n";
                break;
            default:
                echo "Choix invalide ! \n";
        }
            
       }while($choice != 4);

    }
}
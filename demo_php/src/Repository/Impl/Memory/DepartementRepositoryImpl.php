<?php 
namespace App\Repository\Impl\Memory;
use App\Entity\Departement;
use App\Repository\DepartementRepository;

class DepartementRepositoryImpl  implements DepartementRepository {
    private array $departements = [];
    public function __construct(){
        $this->departements[] = new Departement(1,"Informatique");
        $this->departements[] = new Departement(2,"Mathématiques");
        $this->departements[] = new Departement(3,"Physique");
        $this->departements[] = new Departement(4,"Chimie");
    }
    public function findAll(): array {
        return $this->departements; 
    }


   
}
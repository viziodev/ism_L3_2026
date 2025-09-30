<?php 
namespace App\Service\Impl;
use App\Entity\Employe;
use App\Repository\EmployeRepository;
use App\Service\EmployeService;
class EmployeServiceImpl implements EmployeService {
      private EmployeRepository $employeRepository;
      public function __construct(EmployeRepository $employeRepository){
          $this->employeRepository = $employeRepository;    
      }

        public function ajouterEmploye(Employe $employe): void {
            $this->employeRepository->persist($employe);
        }   
        public function listerEmployes(): array {
            return $this->employeRepository->findAll();
        }
        public function listerEmployesParDepart(string $departementName): array {
            return $this->employeRepository->findBy(['departement'=>$departementName]);
        }
        
}
<?php 
namespace App\Service\Impl;

use App\Repository\DepartementRepository;
use App\Service\DepartementService;

class DepartementServiceImpl implements DepartementService {
      private DepartementRepository $departementRepository;
      public function __construct(DepartementRepository $departementRepository){
          $this->departementRepository = $departementRepository;    
      }

        public function listerDepartements(): array {
            return $this->departementRepository->findAll();
        }   
        
}
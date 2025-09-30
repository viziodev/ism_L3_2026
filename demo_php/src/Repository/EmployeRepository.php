<?php 
namespace App\Repository;

use App\Entity\Employe;

interface EmployeRepository{
    public function persist(Employe $employe):void;
    public function findAll():array;
    public function findBy(array $data):array;
    public function findOneBy(array $data): ?Employe;
}
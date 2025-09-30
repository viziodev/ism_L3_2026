<?php 
namespace App\Repository\Impl\Memory;

use App\Entity\Employe;
use App\Repository\EmployeRepository;

class EmployeRepositoryImpl implements EmployeRepository {
    private array $employes = [];
    public function persist(Employe $employe): void {
        $this->employes[] = $employe;
    }
    public function findAll(): array {
        return $this->employes;
    }
    public function findBy(array $data): array {
        return array_filter($this->employes, function(Employe $employe) use ($data) {
            foreach ($data as $key => $value) {
                $getter = 'get' . ucfirst($key);
                if (method_exists($employe, $getter)) {
                    if ($employe->$getter() !== $value) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        });
    }
    public function findOneBy(array $data): ?Employe {
        $results = $this->findBy($data);
        return count($results) > 0 ? array_values($results)[0] : null;
    }

}
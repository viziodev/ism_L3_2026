<?php 
class ServiceFactory {
    public static function getService(string $entityName) {
        $repository = RepositoryFactory::getRepository($entityName);
        $className = "App\\Service\\Impl\\" . $entityName . "ServiceImpl";
        if (class_exists($className)) {
            return new $className($repository);
        }
        throw new Exception("Classe de service non trouvée : " . $className);
    }
}
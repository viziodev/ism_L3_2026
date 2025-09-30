<?php 
class RepositoryFactory {
    public static function getRepository(string $entityName) {
        $className = "App\\Repository\\Impl\\" . PERSITENCE_NAME . "\\" . $entityName . "Repository";
        if (class_exists($className)) {
            return new $className();
        }
        throw new Exception("Classe de repository non trouvée : " . $className);
    }
}
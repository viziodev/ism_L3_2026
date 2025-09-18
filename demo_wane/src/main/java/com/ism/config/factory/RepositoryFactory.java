package com.ism.config.factory;

import com.ism.config.database.DatabaseFactory;
import com.ism.config.database.DatabaseType;
import com.ism.repository.bd.DemandeRepositoryBD;
import com.ism.repository.bd.PatientRepositoryBD;
import com.ism.repository.list.DemandeRepositoryList;
import com.ism.repository.list.PatientRepositoryList;

public final  class RepositoryFactory {

    private RepositoryFactory(){}
    private static PersitenceUnit persitenceUnit= PersitenceUnit.MEMORY;
    private static DatabaseType dbType=DatabaseType.MYSQL;


    public static PersitenceUnit getPersitenceUnit() {
        return persitenceUnit;
    }

    public static void setPersitenceUnit(PersitenceUnit persitenceUnit) {
        RepositoryFactory.persitenceUnit = persitenceUnit;
    }

    public static Object getRepository(EntityEnum entityEnum){
        switch (persitenceUnit){
            case MEMORY:
                return getMemoryRepository(entityEnum);
            case DATABASE:
                return getDatabaseRepository(entityEnum,dbType);
            default:
               throw new UnsupportedOperationException("Type de repository non supporté");
        }
     }

public static Object  getMemoryRepository(EntityEnum entityEnum){
    switch (entityEnum){
        case DEMANDE:
            return new DemandeRepositoryList();
        case PATIENT:
            return new PatientRepositoryList();
        default:
           throw new UnsupportedOperationException("Type de repository non supporté");
    }
    
}

public static Object  getDatabaseRepository(EntityEnum entityEnum,DatabaseType dbType){
    switch (entityEnum){
        case DEMANDE:
            return new DemandeRepositoryBD(DatabaseFactory.getDatabase(dbType));
        case PATIENT:
            return new PatientRepositoryBD(DatabaseFactory.getDatabase(dbType));
        default:
           throw new UnsupportedOperationException("Type de repository non supporté");
    }
    
}



    
    

    
}

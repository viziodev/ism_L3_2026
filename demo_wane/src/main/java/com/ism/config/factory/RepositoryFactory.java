package com.ism.config.factory;

import com.ism.config.AppConfig;
import com.ism.repository.bd.DemandeRepositoryBD;
import com.ism.repository.bd.PatientRepositoryBD;
import com.ism.repository.list.DemandeRepositoryList;
import com.ism.repository.list.PatientRepositoryList;

public final  class RepositoryFactory {

    private RepositoryFactory(){}
    public static Object getRepository(EntityEnum entityEnum){
        switch (AppConfig.getPersitenceUnit()){
            case MEMORY:
                return getMemoryRepository(entityEnum);
            case DATABASE:
                return getDatabaseRepository(entityEnum);
            default:
               throw new UnsupportedOperationException("Type de repository non supporté");
        }
     }

public static Object  getMemoryRepository(EntityEnum entityEnum){
    switch (entityEnum){
        case DEMANDE:
            return DemandeRepositoryList.getInstance();
        case PATIENT:
            return  PatientRepositoryList.getInstance();
        default:
           throw new UnsupportedOperationException("Type de repository non supporté");
    }
    
}

public static Object  getDatabaseRepository(EntityEnum entityEnum){
    switch (entityEnum){
        case DEMANDE:
            return new DemandeRepositoryBD(DatabaseFactory.getDatabase());
        case PATIENT:
            return new PatientRepositoryBD(DatabaseFactory.getDatabase());
        default:
           throw new UnsupportedOperationException("Type de repository non supporté");
    }
    
}



    
    

    
}

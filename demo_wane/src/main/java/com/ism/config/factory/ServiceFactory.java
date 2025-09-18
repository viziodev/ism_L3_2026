package com.ism.config.factory;

import com.ism.repository.DemandeRepository;
import com.ism.repository.PatientRepository;
import com.ism.services.impl.DemandeServiceImpl;
import com.ism.services.impl.PatientServiceImpl;

public  final class ServiceFactory {
    private ServiceFactory() {}

      public  static Object getService(EntityEnum entityEnum){
             return  switch (entityEnum) {
                 case DEMANDE -> new DemandeServiceImpl(
                     (DemandeRepository)RepositoryFactory.getRepository(entityEnum),
                     (PatientRepository)RepositoryFactory.getRepository(EntityEnum.PATIENT)
                     );
                 case PATIENT -> new PatientServiceImpl((PatientRepository)RepositoryFactory.getRepository(entityEnum));
                 default -> throw new UnsupportedOperationException("Type de service non supporté");
        };
     }
            
 }


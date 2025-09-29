package com.ism.config;

import com.ism.config.database.DatabaseType;
import com.ism.config.factory.PersitenceName;


public final class AppConfig {

    private AppConfig(){}
    private static PersitenceName persitenceUnit= PersitenceName.MEMORY;
    private static DatabaseType dbType=DatabaseType.MYSQL;
    public static PersitenceName getPersitenceUnit() {
        return persitenceUnit;
    }
    public static DatabaseType getDbType() {
        return dbType;
    }



}

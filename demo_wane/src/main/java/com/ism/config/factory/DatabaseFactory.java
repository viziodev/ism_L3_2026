package com.ism.config.factory;

import com.ism.config.AppConfig;
import com.ism.config.database.Database;

public class DatabaseFactory {
    private DatabaseFactory() {
    }
    public static Database getDatabase() {
       return AppConfig.getDbType().createDatabase(); 
    }
}

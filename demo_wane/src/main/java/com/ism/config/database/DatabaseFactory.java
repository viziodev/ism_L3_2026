package com.ism.config.database;

public class DatabaseFactory {
    private DatabaseFactory() {
    }
    public static Database getDatabase(DatabaseType type) {
        switch(type) {
            case MYSQL:
                return MysqlData.getInstance();
            default:
                throw new IllegalArgumentException("Unsupported database type: " + type);
        }
    }
}

package com.ism.config.database;

public enum DatabaseType {
    MYSQL {
        @Override
        public Database createDatabase() {
            return new Database(Persistence.persistenceUnitMysql());
        }
    },
    POSTGRES {
        @Override
        public Database createDatabase() {
            return new Database(Persistence.persistenceUnitPostgres());
        }
    };
    public abstract Database createDatabase();
}


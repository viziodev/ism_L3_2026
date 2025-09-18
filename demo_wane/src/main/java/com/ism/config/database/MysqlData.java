package com.ism.config.database;

public class MysqlData  extends Database {
    private static MysqlData instance;
    public static MysqlData getInstance() {
        if (instance == null) {
            instance = new MysqlData();
        }
        return instance;
    }
    public MysqlData() {
        super(
            "com.mysql.cj.jdbc.Driver",
            "jdbc:mysql://localhost:8889/ism_db",
            "root",
            "root"
        );
    }
}

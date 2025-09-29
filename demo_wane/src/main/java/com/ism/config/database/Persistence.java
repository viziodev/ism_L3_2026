package com.ism.config.database;

import java.util.HashMap;
import java.util.Map;

public class Persistence{

    private Persistence(){
    }
    private static Persistence instance;
    public static Persistence getInstance() {
        if (instance == null) {
            instance = new Persistence();
        }
        return instance;
    }
    public  static   Map<String,String>  persistenceUnitMysql() {
           Map<String,String> map=new HashMap<>();
             map.put("driver", "com.mysql.cj.jdbc.Driver");
             map.put("url", "jdbc:mysql://localhost:8889/ism_db");
             map.put("user", "root");
             map.put("user", "root");
            return map;
    }
    public  static   Map<String,String>  persistenceUnitPostgres() {
           Map<String,String> map=new HashMap<>();
             map.put("driver", "com.mysql.cj.jdbc.Driver");
             map.put("url", "jdbc:mysql://localhost:8889/ism_db");
             map.put("user", "root");
             map.put("user", "root");
            return map;
    }
}

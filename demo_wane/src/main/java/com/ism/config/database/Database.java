package com.ism.config.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


public abstract class Database {
    protected Connection connection=null;
  


    public Connection getConnection() {
        return connection;
    }
   
  protected Database(String driver, String url, String user, String password) {
    
    try {
            Class.forName(driver);
            connection = DriverManager.getConnection(url,user,password);
            
             System.out.println("Connexion reussie");
        } catch (SQLException e) {
           
            e.printStackTrace();
          } catch (ClassNotFoundException e) {
        e.printStackTrace();
     }

    }
  public void closeConnection() {
      if (connection!=null) {
          try {
              connection.close();
          } catch (SQLException e) {
              e.printStackTrace();
          }
      }
  }

  public boolean isConnected() {
      return connection!=null;
  }

    public <T> List<T> fetchAll(PreparedStatement ps,Convert<T> convert) throws SQLException {
      try (var rs = ps.executeQuery()) {
          var entitys = new java.util.ArrayList<T>();
          while (rs.next()) {
              var entity = convert.toEntity(rs);
              entitys.add(entity);
          }
          return entitys;
      }
      catch (SQLException e) {
          e.printStackTrace();
      }
      return java.util.Collections.emptyList();
  }

    public <T> Optional<T> fetch(PreparedStatement ps,Convert<T> convert) throws SQLException {
      try (var rs = ps.executeQuery()) {
          if (rs.next()) {
           return Optional.of(convert.toEntity(rs));
          }
      }
      catch (SQLException e) {
          e.printStackTrace();
      }
      return Optional.empty();
  }


             

  

}
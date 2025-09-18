package com.ism.repository.bd;


import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import com.ism.config.database.Database;
import com.ism.entity.Patient;
import com.ism.repository.PatientRepository;

public class PatientRepositoryBD implements PatientRepository{

  private static final String SELECT_FROM_PATIENT = "SELECT * FROM patient";
  private static final String INSERT_INTO_PATIENT_NAME_TEL_VALUES = "insert into patient(name,tel) values(?,?)";
  private static final String SELECT_FROM_PATIENT_WHERE_TEL = "select * from patient where tel=?";
  private Database database;


  public PatientRepositoryBD(Database database) {
       this.database = database;
  }



  @Override
  public int insert(Patient patient) {
     
 try {
        if (!database.isConnected()) {
            throw new SQLException("No database connection");
        }
        try (var ps = database.getConnection().prepareStatement(INSERT_INTO_PATIENT_NAME_TEL_VALUES, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, patient.getName());
            ps.setString(2, patient.getTel());
            int affectedRows = ps.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Inserting patient failed, no rows affected.");
            }
            try (var rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                   return rs.getInt(1);
                } else {
                    throw new SQLException("Inserting patient failed, no ID obtained.");
                }
            }
        }
      } catch (SQLException e) {
        e.printStackTrace();
      }
      return 0;
  }



  @Override
  public Optional<Patient> findByTel(String tel) {

      //Execute sql
      try {
        if (!database.isConnected()) {
            throw new SQLException("No database connection");
        }
        try (var ps = database.getConnection().prepareStatement(SELECT_FROM_PATIENT_WHERE_TEL)) {
            ps.setString(1, tel);
            database.fetch(ps,this::toEntity);
        } 
      } catch (SQLException e) {
        e.printStackTrace();
      }
       return Optional.empty();
   
  }



  @Override
  public List<Patient> findAll() {
      try (var ps = database.getConnection().prepareStatement(SELECT_FROM_PATIENT)) {
      return database.fetchAll(ps, this::toEntity);

      } catch (SQLException e) {
          e.printStackTrace();
      }
      return java.util.Collections.emptyList();
  }
/* 
  private List<Patient> fetchAll(PreparedStatement ps) throws SQLException {
      try (var rs = ps.executeQuery()) {
          var patients = new java.util.ArrayList<Patient>();
          while (rs.next()) {
              var patient = toEntity(rs);
              patients.add(patient);
          }
          return patients;
      }
      catch (SQLException e) {
          e.printStackTrace();
      }
      return java.util.Collections.emptyList();
  }

    private Optional<Patient> fetch(PreparedStatement ps) throws SQLException {
      try (var rs = ps.executeQuery()) {
          if (rs.next()) {
           return Optional.of(toEntity(rs));
          }
      }
      catch (SQLException e) {
          e.printStackTrace();
      }
      return Optional.empty();
  }

  */

public Patient toEntity(java.sql.ResultSet rs) throws SQLException {
    var patient = new Patient();
    patient.setId(rs.getInt("id"));
    patient.setName(rs.getString("name"));
    patient.setTel(rs.getString("tel"));
    return patient;
}
}

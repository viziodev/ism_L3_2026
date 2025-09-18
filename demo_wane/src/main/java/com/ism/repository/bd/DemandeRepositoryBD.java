package com.ism.repository.bd;


import java.sql.SQLException;
import java.util.List;

import com.ism.config.database.Database;
import com.ism.entity.Demande;
import com.ism.entity.Patient;
import com.ism.entity.StatutDemandeEnum;
import com.ism.repository.DemandeRepository;

public class DemandeRepositoryBD implements DemandeRepository {

         private static final String SELECT_FROM_DEMANDE = "SELECT * FROM demande";
         private static final String SELECT_FROM_DEMANDE_WHERE_STATUT = "SELECT * FROM demande WHERE statut=?";
         private static final String INSERT="INSERT INTO demande (id,patient_id,statut,date_demande,num) VALUES (NULL,?,?,?.?)";
       private Database database;

  public DemandeRepositoryBD(Database database) {
       this.database = database;
  }


    @Override
    public int insert(Demande demande) {

        try (var ps = database.getConnection().prepareStatement(INSERT, java.sql.Statement.RETURN_GENERATED_KEYS)) {
             ps.setInt(1, demande.getPatient().getId());
             ps.setString(2, demande.getStatut().name());
             ps.setString(3, demande.getDate().toString());
            ps.setString(4, demande.getNum());
            try (var rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                   return  rs.getInt(1);
                } else {
                    throw new SQLException("Inserting patient failed, no ID obtained.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();    
        }
        return 0;
    }

    @Override
    public List<Demande> selectByStatut(StatutDemandeEnum statut) {
        try (var ps = database.getConnection().prepareStatement(SELECT_FROM_DEMANDE_WHERE_STATUT)) {
               ps.setString(1, statut.name());
              return database.fetchAll(ps, this::toEntity);
        } catch (Exception e) {
            e.printStackTrace();    
        }
        return java.util.Collections.emptyList();
    }

    @Override
    public List<Demande> findAll() {
        try (var ps = database.getConnection().prepareStatement(SELECT_FROM_DEMANDE)) {
            return database.fetchAll(ps, this::toEntity);
        } catch (Exception e) {
            e.printStackTrace();    
        }
        return java.util.Collections.emptyList();
    }
/* 
    private List<Demande> fetchAll(PreparedStatement ps) {
             try (var rs = ps.executeQuery()) {
                List<Demande> demandes = new java.util.ArrayList<>();
                while (rs.next()) {
                    Demande demande = new Demande();
                    demande.setId(rs.getInt("id"));
                    demande.setDate(rs.getDate("date_demande").toLocalDate());
                    demande.setStatut(StatutDemandeEnum.valueOf(rs.getString("statut")));
                    demande.setNum(rs.getString("num"));
                    demande.setPatient(new Patient(rs.getInt("patient_id")));
                    demandes.add(demande);
                }
                return demandes;
            }
         catch (SQLException e) {
            e.printStackTrace();
        }
        return java.util.Collections.emptyList();
    }
*/

public Demande toEntity(java.sql.ResultSet rs) throws SQLException {
     Demande demande = new Demande();
                    demande.setId(rs.getInt("id"));
                    demande.setDate(rs.getDate("date_demande").toLocalDate());
                    demande.setStatut(StatutDemandeEnum.valueOf(rs.getString("statut")));
                    demande.setNum(rs.getString("num"));
                    demande.setPatient(new Patient(rs.getInt("patient_id")));
           return demande;
    }
}

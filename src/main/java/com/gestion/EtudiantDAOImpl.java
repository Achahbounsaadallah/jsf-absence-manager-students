package com.gestion;



import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAOImpl implements EtudiantDAO {
    
    @Override
    public void ajouter(Etudiant etudiant) throws Exception {
        String sql = "INSERT INTO etudiant (nom, prenom, cne, niveau, heures_absence, heures_cours) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, etudiant.getNom());
            stmt.setString(2, etudiant.getPrenom());
            stmt.setString(3, etudiant.getCne());
            stmt.setString(4, etudiant.getNiveau());
            stmt.setInt(5, etudiant.getHeuresAbsence());
            stmt.setInt(6, etudiant.getHeuresCours());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new Exception("Erreur lors de l'ajout de l'étudiant: " + e.getMessage(), e);
        } finally {
            if (stmt != null) stmt.close();
            DatabaseConnection.closeConnection(conn);
        }
    }
    
    @Override
    public Etudiant trouverParId(Long id) throws Exception {
        String sql = "SELECT * FROM etudiant WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setLong(1, id);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToEtudiant(rs);
            }
            return null;
            
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la recherche de l'étudiant: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            DatabaseConnection.closeConnection(conn);
        }
    }
    
    @Override
    public List<Etudiant> trouverTous() throws Exception {
        String sql = "SELECT * FROM etudiant ORDER BY nom, prenom";
        List<Etudiant> etudiants = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                etudiants.add(mapResultSetToEtudiant(rs));
            }
            
            return etudiants;
            
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la récupération des étudiants: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            DatabaseConnection.closeConnection(conn);
        }
    }
    
    @Override
    public void modifier(Etudiant etudiant) throws Exception {
        String sql = "UPDATE etudiant SET nom=?, prenom=?, cne=?, niveau=?, " +
                     "heures_absence=?, heures_cours=? WHERE id=?";
        
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, etudiant.getNom());
            stmt.setString(2, etudiant.getPrenom());
            stmt.setString(3, etudiant.getCne());
            stmt.setString(4, etudiant.getNiveau());
            stmt.setInt(5, etudiant.getHeuresAbsence());
            stmt.setInt(6, etudiant.getHeuresCours());
            stmt.setLong(7, etudiant.getId());
            
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la modification de l'étudiant: " + e.getMessage(), e);
        } finally {
            if (stmt != null) stmt.close();
            DatabaseConnection.closeConnection(conn);
        }
    }
    
    @Override
    public void supprimer(Long id) throws Exception {
        String sql = "DELETE FROM etudiant WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setLong(1, id);
            stmt.executeUpdate();
            
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la suppression de l'étudiant: " + e.getMessage(), e);
        } finally {
            if (stmt != null) stmt.close();
            DatabaseConnection.closeConnection(conn);
        }
    }
    
    @Override
    public List<Etudiant> genererListeNoire(double seuilTaux) throws Exception {
        String sql = "SELECT * FROM etudiant WHERE (heures_absence * 100.0 / heures_cours) >= ? " +
                     "ORDER BY heures_absence DESC, nom ASC";
        
        List<Etudiant> listeNoire = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, seuilTaux);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                listeNoire.add(mapResultSetToEtudiant(rs));
            }
            
            return listeNoire;
            
        } catch (SQLException e) {
            throw new Exception("Erreur lors de la génération de la liste noire: " + e.getMessage(), e);
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            DatabaseConnection.closeConnection(conn);
        }
    }
    
    // Méthode utilitaire pour mapper ResultSet vers Etudiant
    private Etudiant mapResultSetToEtudiant(ResultSet rs) throws SQLException {
        Etudiant etudiant = new Etudiant();
        etudiant.setId(rs.getLong("id"));
        etudiant.setNom(rs.getString("nom"));
        etudiant.setPrenom(rs.getString("prenom"));
        etudiant.setCne(rs.getString("cne"));
        etudiant.setNiveau(rs.getString("niveau"));
        etudiant.setHeuresAbsence(rs.getInt("heures_absence"));
        etudiant.setHeuresCours(rs.getInt("heures_cours"));
        return etudiant;
    }
}
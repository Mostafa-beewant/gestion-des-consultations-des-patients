package com.gestionpatients.dao;

import com.gestionpatients.model.Patient;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    
    public void ajouterPatient(Patient patient) throws SQLException {
        String sql = """
            INSERT INTO patients (nom, prenom, numeroSecu, dateNaissance, adresse, telephone, email, groupeSanguin, antecedents)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, patient.getNom());
            pstmt.setString(2, patient.getPrenom());
            pstmt.setString(3, patient.getNumeroSecu());
            pstmt.setString(4, patient.getDateNaissance() != null ? patient.getDateNaissance().toString() : null);
            pstmt.setString(5, patient.getAdresse());
            pstmt.setString(6, patient.getTelephone());
            pstmt.setString(7, patient.getEmail());
            pstmt.setString(8, patient.getGroupeSanguin());
            pstmt.setString(9, patient.getAntecedents());
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    patient.setId(rs.getInt(1));
                }
            }
        }
    }
    
    public void modifierPatient(Patient patient) throws SQLException {
        String sql = """
            UPDATE patients 
            SET nom = ?, prenom = ?, numeroSecu = ?, dateNaissance = ?, adresse = ?, 
                telephone = ?, email = ?, groupeSanguin = ?, antecedents = ?
            WHERE id = ?
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, patient.getNom());
            pstmt.setString(2, patient.getPrenom());
            pstmt.setString(3, patient.getNumeroSecu());
            pstmt.setString(4, patient.getDateNaissance() != null ? patient.getDateNaissance().toString() : null);
            pstmt.setString(5, patient.getAdresse());
            pstmt.setString(6, patient.getTelephone());
            pstmt.setString(7, patient.getEmail());
            pstmt.setString(8, patient.getGroupeSanguin());
            pstmt.setString(9, patient.getAntecedents());
            pstmt.setInt(10, patient.getId());
            
            pstmt.executeUpdate();
        }
    }
    
    public void supprimerPatient(int id) throws SQLException {
        String sql = "DELETE FROM patients WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    public Patient getPatientById(int id) throws SQLException {
        String sql = "SELECT * FROM patients WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPatient(rs);
                }
            }
        }
        return null;
    }
    
    public List<Patient> getAllPatients() throws SQLException {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients ORDER BY nom, prenom";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                patients.add(mapResultSetToPatient(rs));
            }
        }
        return patients;
    }
    
    public List<Patient> rechercherPatients(String recherche) throws SQLException {
        List<Patient> patients = new ArrayList<>();
        String sql = """
            SELECT * FROM patients 
            WHERE nom LIKE ? OR prenom LIKE ? OR numeroSecu LIKE ?
            ORDER BY nom, prenom
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + recherche + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    patients.add(mapResultSetToPatient(rs));
                }
            }
        }
        return patients;
    }
    
    private Patient mapResultSetToPatient(ResultSet rs) throws SQLException {
        Patient patient = new Patient();
        patient.setId(rs.getInt("id"));
        patient.setNom(rs.getString("nom"));
        patient.setPrenom(rs.getString("prenom"));
        patient.setNumeroSecu(rs.getString("numeroSecu"));
        
        String dateNaissanceStr = rs.getString("dateNaissance");
        if (dateNaissanceStr != null) {
            patient.setDateNaissance(LocalDate.parse(dateNaissanceStr));
        }
        
        patient.setAdresse(rs.getString("adresse"));
        patient.setTelephone(rs.getString("telephone"));
        patient.setEmail(rs.getString("email"));
        patient.setGroupeSanguin(rs.getString("groupeSanguin"));
        patient.setAntecedents(rs.getString("antecedents"));
        
        return patient;
    }
}


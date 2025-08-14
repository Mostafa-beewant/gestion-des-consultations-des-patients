package com.gestionpatients.dao;

import com.gestionpatients.model.Consultation;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ConsultationDAO {
    
    public void ajouterConsultation(Consultation consultation) throws SQLException {
        String sql = """
            INSERT INTO consultations (patientId, dateConsultation, motif, diagnostic, traitement, observations, medecin, prix)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, consultation.getPatientId());
            pstmt.setString(2, consultation.getDateConsultation().toString());
            pstmt.setString(3, consultation.getMotif());
            pstmt.setString(4, consultation.getDiagnostic());
            pstmt.setString(5, consultation.getTraitement());
            pstmt.setString(6, consultation.getObservations());
            pstmt.setString(7, consultation.getMedecin());
            pstmt.setDouble(8, consultation.getPrix());
            
            pstmt.executeUpdate();
            
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    consultation.setId(rs.getInt(1));
                }
            }
        }
    }
    
    public void modifierConsultation(Consultation consultation) throws SQLException {
        String sql = """
            UPDATE consultations 
            SET patientId = ?, dateConsultation = ?, motif = ?, diagnostic = ?, 
                traitement = ?, observations = ?, medecin = ?, prix = ?
            WHERE id = ?
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, consultation.getPatientId());
            pstmt.setString(2, consultation.getDateConsultation().toString());
            pstmt.setString(3, consultation.getMotif());
            pstmt.setString(4, consultation.getDiagnostic());
            pstmt.setString(5, consultation.getTraitement());
            pstmt.setString(6, consultation.getObservations());
            pstmt.setString(7, consultation.getMedecin());
            pstmt.setDouble(8, consultation.getPrix());
            pstmt.setInt(9, consultation.getId());
            
            pstmt.executeUpdate();
        }
    }
    
    public void supprimerConsultation(int id) throws SQLException {
        String sql = "DELETE FROM consultations WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
    
    public Consultation getConsultationById(int id) throws SQLException {
        String sql = "SELECT * FROM consultations WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToConsultation(rs);
                }
            }
        }
        return null;
    }
    
    public List<Consultation> getAllConsultations() throws SQLException {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultations ORDER BY dateConsultation DESC";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                consultations.add(mapResultSetToConsultation(rs));
            }
        }
        return consultations;
    }
    
    public List<Consultation> getConsultationsByPatient(int patientId) throws SQLException {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultations WHERE patientId = ? ORDER BY dateConsultation DESC";
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, patientId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    consultations.add(mapResultSetToConsultation(rs));
                }
            }
        }
        return consultations;
    }
    
    public List<Consultation> rechercherConsultations(String recherche) throws SQLException {
        List<Consultation> consultations = new ArrayList<>();
        String sql = """
            SELECT * FROM consultations 
            WHERE motif LIKE ? OR diagnostic LIKE ? OR medecin LIKE ?
            ORDER BY dateConsultation DESC
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            String searchPattern = "%" + recherche + "%";
            pstmt.setString(1, searchPattern);
            pstmt.setString(2, searchPattern);
            pstmt.setString(3, searchPattern);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    consultations.add(mapResultSetToConsultation(rs));
                }
            }
        }
        return consultations;
    }
    
    private Consultation mapResultSetToConsultation(ResultSet rs) throws SQLException {
        Consultation consultation = new Consultation();
        consultation.setId(rs.getInt("id"));
        consultation.setPatientId(rs.getInt("patientId"));
        
        String dateConsultationStr = rs.getString("dateConsultation");
        if (dateConsultationStr != null) {
            consultation.setDateConsultation(LocalDateTime.parse(dateConsultationStr));
        }
        
        consultation.setMotif(rs.getString("motif"));
        consultation.setDiagnostic(rs.getString("diagnostic"));
        consultation.setTraitement(rs.getString("traitement"));
        consultation.setObservations(rs.getString("observations"));
        consultation.setMedecin(rs.getString("medecin"));
        consultation.setPrix(rs.getDouble("prix"));
        
        return consultation;
    }
}


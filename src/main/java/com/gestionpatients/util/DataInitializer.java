package com.gestionpatients.util;

import com.gestionpatients.dao.PatientDAO;
import com.gestionpatients.dao.ConsultationDAO;
import com.gestionpatients.model.Patient;
import com.gestionpatients.model.Consultation;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Classe utilitaire pour initialiser la base de données avec des données d'exemple
 */
public class DataInitializer {
    
    private final PatientDAO patientDAO;
    private final ConsultationDAO consultationDAO;
    
    public DataInitializer() {
        this.patientDAO = new PatientDAO();
        this.consultationDAO = new ConsultationDAO();
    }
    
    /**
     * Initialise la base de données avec des données d'exemple
     */
    public void initializeWithSampleData() {
        try {
            System.out.println("🏥 Initialisation de la base de données avec des données d'exemple...");
            
            // Créer des patients d'exemple
            Patient patient1 = createSamplePatient("Dupont", "Jean", "123456789012345", 
                LocalDate.of(1985, 3, 15), "123 Rue de la Paix, 75001 Paris", 
                "01.23.45.67.89", "jean.dupont@email.com", "A+", 
                "Allergie aux pénicillines, hypertension légère");
            
            Patient patient2 = createSamplePatient("Martin", "Marie", "987654321098765", 
                LocalDate.of(1990, 7, 22), "456 Avenue des Champs, 69000 Lyon", 
                "04.56.78.90.12", "marie.martin@email.com", "O+", 
                "Aucun antécédent notable");
            
            Patient patient3 = createSamplePatient("Bernard", "Pierre", "111222333444555", 
                LocalDate.of(1978, 11, 8), "789 Boulevard Central, 13000 Marseille", 
                "04.91.23.45.67", "pierre.bernard@email.com", "B-", 
                "Diabète de type 2, surpoids");
            
            // Créer des consultations d'exemple
            createSampleConsultation(patient1, LocalDateTime.of(2024, 8, 14, 9, 0), 
                "Dr. Dubois", "Consultation de routine", "État général satisfaisant", 
                "Contrôle tension artérielle", "Tension normale, continuer surveillance", 45.00);
            
            createSampleConsultation(patient2, LocalDateTime.of(2024, 8, 14, 10, 30), 
                "Dr. Moreau", "Douleurs abdominales", "Colite probable", 
                "Antispasmodiques, régime pauvre en fibres", "Symptômes en amélioration", 60.00);
            
            createSampleConsultation(patient3, LocalDateTime.of(2024, 8, 14, 14, 0), 
                "Dr. Leroy", "Suivi diabète", "Glycémie élevée", 
                "Ajustement traitement, régime strict", "Nécessite surveillance rapprochée", 55.00);
            
            createSampleConsultation(patient1, LocalDateTime.of(2024, 8, 13, 16, 0), 
                "Dr. Dubois", "Suivi hypertension", "Tension artérielle stable", 
                "Continuer traitement actuel", "Bonne observance thérapeutique", 45.00);
            
            System.out.println("✅ Base de données initialisée avec succès !");
            System.out.println("📊 Données créées :");
            System.out.println("   - 3 patients");
            System.out.println("   - 4 consultations");
            
        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de l'initialisation : " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Crée un patient d'exemple
     */
    private Patient createSamplePatient(String nom, String prenom, String numeroSecu, 
                                      LocalDate dateNaissance, String adresse, String telephone, 
                                      String email, String groupeSanguin, String antecedents) throws SQLException {
        
        Patient patient = new Patient();
        patient.setNom(nom);
        patient.setPrenom(prenom);
        patient.setNumeroSecu(numeroSecu);
        patient.setDateNaissance(dateNaissance);
        patient.setAdresse(adresse);
        patient.setTelephone(telephone);
        patient.setEmail(email);
        patient.setGroupeSanguin(groupeSanguin);
        patient.setAntecedents(antecedents);
        
        patientDAO.ajouterPatient(patient);
        System.out.println("👤 Patient créé : " + nom + " " + prenom);
        
        return patient;
    }
    
    /**
     * Crée une consultation d'exemple
     */
    private void createSampleConsultation(Patient patient, LocalDateTime dateConsultation, 
                                        String medecin, String motif, String diagnostic, 
                                        String traitement, String observations, double prix) throws SQLException {
        
        Consultation consultation = new Consultation();
        consultation.setPatientId(patient.getId());
        consultation.setDateConsultation(dateConsultation);
        consultation.setMedecin(medecin);
        consultation.setMotif(motif);
        consultation.setDiagnostic(diagnostic);
        consultation.setTraitement(traitement);
        consultation.setObservations(observations);
        consultation.setPrix(prix);
        
        consultationDAO.ajouterConsultation(consultation);
        System.out.println("🏥 Consultation créée pour " + patient.getNom() + " " + patient.getPrenom());
    }
    
    /**
     * Méthode principale pour tester l'initialisation
     */
    public static void main(String[] args) {
        DataInitializer initializer = new DataInitializer();
        initializer.initializeWithSampleData();
    }
}

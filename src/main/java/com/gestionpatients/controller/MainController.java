package com.gestionpatients.controller;

import com.gestionpatients.dao.ConsultationDAO;
import com.gestionpatients.dao.PatientDAO;
import com.gestionpatients.model.Consultation;
import com.gestionpatients.model.Patient;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MainController {

    @FXML private TableView<Patient> tablePatients;
    @FXML private TableView<Consultation> tableConsultations;
    
    // Colonnes des patients
    @FXML private TableColumn<Patient, Integer> colId;
    @FXML private TableColumn<Patient, String> colNom, colPrenom, colNumeroSecu, colTelephone, colEmail, colGroupeSanguin;
    @FXML private TableColumn<Patient, LocalDate> colDateNaissance;
    
    // Colonnes des consultations
    @FXML private TableColumn<Consultation, Integer> colConsultationId;
    @FXML private TableColumn<Consultation, String> colPatient, colMotif, colDiagnostic, colMedecin;
    @FXML private TableColumn<Consultation, LocalDateTime> colDateConsultation;
    @FXML private TableColumn<Consultation, Double> colPrix;
    
    // Champs de recherche
    @FXML private TextField recherchePatient, rechercheConsultation;
    
    // Statistiques
    @FXML private Label statTotalPatients, statTotalConsultations, statChiffreAffaires;
    
    // DAOs
    private PatientDAO patientDAO;
    private ConsultationDAO consultationDAO;
    
    // Listes observables
    private ObservableList<Patient> patientsList;
    private ObservableList<Consultation> consultationsList;
    
    @FXML
    public void initialize() {
        patientDAO = new PatientDAO();
        consultationDAO = new ConsultationDAO();
        
        patientsList = FXCollections.observableArrayList();
        consultationsList = FXCollections.observableArrayList();
        
        initialiserTablePatients();
        initialiserTableConsultations();
        chargerDonnees();
        actualiserStatistiques();
    }
    
    private void initialiserTablePatients() {
        // Configuration des colonnes
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colNumeroSecu.setCellValueFactory(new PropertyValueFactory<>("numeroSecu"));
        colDateNaissance.setCellValueFactory(new PropertyValueFactory<>("dateNaissance"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colGroupeSanguin.setCellValueFactory(new PropertyValueFactory<>("groupeSanguin"));
        
        // Formatage de la date
        colDateNaissance.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (empty || date == null) {
                    setText(null);
                } else {
                    setText(date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                }
            }
        });
        
        tablePatients.setItems(patientsList);
        tablePatients.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }
    
    private void initialiserTableConsultations() {
        // Configuration des colonnes
        colConsultationId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colDateConsultation.setCellValueFactory(new PropertyValueFactory<>("dateConsultation"));
        colMotif.setCellValueFactory(new PropertyValueFactory<>("motif"));
        colDiagnostic.setCellValueFactory(new PropertyValueFactory<>("diagnostic"));
        colMedecin.setCellValueFactory(new PropertyValueFactory<>("medecin"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        
        // Colonne patient (nom + prénom)
        colPatient.setCellValueFactory(cellData -> {
            int patientId = cellData.getValue().getPatientId();
            try {
                Patient patient = patientDAO.getPatientById(patientId);
                if (patient != null) {
                    return new SimpleStringProperty(patient.getNom() + " " + patient.getPrenom());
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return new SimpleStringProperty("Patient inconnu");
        });
        
        // Formatage de la date et heure
        colDateConsultation.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(LocalDateTime dateTime, boolean empty) {
                super.updateItem(dateTime, empty);
                if (empty || dateTime == null) {
                    setText(null);
                } else {
                    setText(dateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
                }
            }
        });
        
        // Formatage du prix
        colPrix.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Double prix, boolean empty) {
                super.updateItem(prix, empty);
                if (empty || prix == null) {
                    setText(null);
                } else {
                    setText(String.format("%.2f €", prix));
                }
            }
        });
        
        tableConsultations.setItems(consultationsList);
        tableConsultations.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    }
    
    private void chargerDonnees() {
        try {
            // Charger les patients
            List<Patient> patients = patientDAO.getAllPatients();
            patientsList.clear();
            patientsList.addAll(patients);
            
            // Charger les consultations
            List<Consultation> consultations = consultationDAO.getAllConsultations();
            consultationsList.clear();
            consultationsList.addAll(consultations);
            
        } catch (SQLException e) {
            afficherErreur("Erreur de base de données", "Impossible de charger les données", e.getMessage());
        }
    }
    
    @FXML
    private void nouveauPatient() {
        ouvrirFormulairePatient(null);
    }
    
    @FXML
    private void modifierPatient() {
        Patient patientSelectionne = tablePatients.getSelectionModel().getSelectedItem();
        if (patientSelectionne == null) {
            afficherAlerte("Aucune sélection", "Veuillez sélectionner un patient à modifier.");
            return;
        }
        ouvrirFormulairePatient(patientSelectionne);
    }
    
    @FXML
    private void supprimerPatient() {
        Patient patientSelectionne = tablePatients.getSelectionModel().getSelectedItem();
        if (patientSelectionne == null) {
            afficherAlerte("Aucune sélection", "Veuillez sélectionner un patient à supprimer.");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation de suppression");
        alert.setHeaderText("Supprimer le patient");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer " + patientSelectionne.getNom() + " " + patientSelectionne.getPrenom() + " ?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    patientDAO.supprimerPatient(patientSelectionne.getId());
                    patientsList.remove(patientSelectionne);
                    actualiserStatistiques();
                    afficherSucces("Patient supprimé", "Le patient a été supprimé avec succès.");
                } catch (SQLException e) {
                    afficherErreur("Erreur", "Impossible de supprimer le patient", e.getMessage());
                }
            }
        });
    }
    
    @FXML
    private void rechercherPatients() {
        String recherche = recherchePatient.getText().trim();
        if (recherche.isEmpty()) {
            chargerDonnees();
            return;
        }
        
        try {
            List<Patient> patients = patientDAO.rechercherPatients(recherche);
            patientsList.clear();
            patientsList.addAll(patients);
        } catch (SQLException e) {
            afficherErreur("Erreur de recherche", "Impossible d'effectuer la recherche", e.getMessage());
        }
    }
    
    @FXML
    private void nouvelleConsultation() {
        if (patientsList.isEmpty()) {
            afficherAlerte("Aucun patient", "Veuillez d'abord ajouter des patients avant de créer des consultations.");
            return;
        }
        ouvrirFormulaireConsultation(null);
    }
    
    @FXML
    private void modifierConsultation() {
        Consultation consultationSelectionnee = tableConsultations.getSelectionModel().getSelectedItem();
        if (consultationSelectionnee == null) {
            afficherAlerte("Aucune sélection", "Veuillez sélectionner une consultation à modifier.");
            return;
        }
        ouvrirFormulaireConsultation(consultationSelectionnee);
    }
    
    @FXML
    private void supprimerConsultation() {
        Consultation consultationSelectionnee = tableConsultations.getSelectionModel().getSelectedItem();
        if (consultationSelectionnee == null) {
            afficherAlerte("Aucune sélection", "Veuillez sélectionner une consultation à supprimer.");
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation de suppression");
        alert.setHeaderText("Supprimer la consultation");
        alert.setContentText("Êtes-vous sûr de vouloir supprimer cette consultation ?");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    consultationDAO.supprimerConsultation(consultationSelectionnee.getId());
                    consultationsList.remove(consultationSelectionnee);
                    actualiserStatistiques();
                    afficherSucces("Consultation supprimée", "La consultation a été supprimée avec succès.");
                } catch (SQLException e) {
                    afficherErreur("Erreur", "Impossible de supprimer la consultation", e.getMessage());
                }
            }
        });
    }
    
    @FXML
    private void rechercherConsultations() {
        String recherche = rechercheConsultation.getText().trim();
        if (recherche.isEmpty()) {
            chargerDonnees();
            return;
        }
        
        try {
            List<Consultation> consultations = consultationDAO.rechercherConsultations(recherche);
            consultationsList.clear();
            consultationsList.addAll(consultations);
        } catch (SQLException e) {
            afficherErreur("Erreur de recherche", "Impossible d'effectuer la recherche", e.getMessage());
        }
    }
    
    @FXML
    private void actualiserStatistiques() {
        try {
            int totalPatients = patientDAO.getAllPatients().size();
            int totalConsultations = consultationDAO.getAllConsultations().size();
            
            double chiffreAffaires = consultationsList.stream()
                    .mapToDouble(Consultation::getPrix)
                    .sum();
            
            statTotalPatients.setText(String.valueOf(totalPatients));
            statTotalConsultations.setText(String.valueOf(totalConsultations));
            statChiffreAffaires.setText(String.format("%.2f €", chiffreAffaires));
            
        } catch (SQLException e) {
            afficherErreur("Erreur", "Impossible de charger les statistiques", e.getMessage());
        }
    }
    
    private void ouvrirFormulairePatient(Patient patient) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/PatientForm.fxml"));
            Parent root = loader.load();
            
            PatientFormController controller = loader.getController();
            if (patient != null) {
                controller.setPatient(patient);
            }
            
            Stage stage = new Stage();
            stage.setTitle(patient == null ? "Nouveau Patient" : "Modifier Patient");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            
            controller.setStage(stage);
            controller.setMainController(this);
            
            stage.showAndWait();
            
        } catch (IOException e) {
            afficherErreur("Erreur", "Impossible d'ouvrir le formulaire", e.getMessage());
        }
    }
    
    private void ouvrirFormulaireConsultation(Consultation consultation) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ConsultationForm.fxml"));
            Parent root = loader.load();
            
            ConsultationFormController controller = loader.getController();
            if (consultation != null) {
                controller.setConsultation(consultation);
            }
            
            Stage stage = new Stage();
            stage.setTitle(consultation == null ? "Nouvelle Consultation" : "Modifier Consultation");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            
            controller.setStage(stage);
            controller.setMainController(this);
            controller.setPatientsList(patientsList);
            
            stage.showAndWait();
            
        } catch (IOException e) {
            afficherErreur("Erreur", "Impossible d'ouvrir le formulaire", e.getMessage());
        }
    }
    
    public void rafraichirDonnees() {
        chargerDonnees();
        actualiserStatistiques();
    }
    
    private void afficherAlerte(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void afficherSucces(String titre, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void afficherErreur(String titre, String header, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titre);
        alert.setHeaderText(header);
        alert.setContentText(message);
        alert.showAndWait();
    }
}


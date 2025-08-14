package com.gestionpatients.controller;

import com.gestionpatients.dao.ConsultationDAO;
import com.gestionpatients.model.Consultation;
import com.gestionpatients.model.Patient;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ConsultationFormController {

    @FXML private Label formTitle;
    @FXML private ComboBox<Patient> patientCombo;
    @FXML private DatePicker dateConsultationPicker;
    @FXML private Spinner<Integer> heureSpinner, minuteSpinner;
    @FXML private TextField medecinField, prixField;
    @FXML private TextArea motifArea, diagnosticArea, traitementArea, observationsArea;
    
    private Consultation consultation;
    private ConsultationDAO consultationDAO;
    private Stage stage;
    private MainController mainController;
    private ObservableList<Patient> patientsList;
    
    @FXML
    public void initialize() {
        consultationDAO = new ConsultationDAO();
        
        // Configurer les spinners pour l'heure
        SpinnerValueFactory<Integer> heureFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 9);
        SpinnerValueFactory<Integer> minuteFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0, 15);
        
        heureSpinner.setValueFactory(heureFactory);
        minuteSpinner.setValueFactory(minuteFactory);
        
        // Configurer le DatePicker
        dateConsultationPicker.setValue(LocalDate.now());
        dateConsultationPicker.setConverter(new StringConverter<LocalDate>() {
            private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            
            @Override
            public String toString(LocalDate date) {
                return date != null ? formatter.format(date) : "";
            }
            
            @Override
            public LocalDate fromString(String string) {
                return string != null && !string.isEmpty() ? LocalDate.parse(string, formatter) : null;
            }
        });
        
        // Configurer le champ prix
        prixField.setText("0.00");
        
        // Validation des champs obligatoires
        medecinField.textProperty().addListener((observable, oldValue, newValue) -> {
            medecinField.setStyle(newValue.trim().isEmpty() ? "-fx-border-color: red;" : "");
        });
        
        motifArea.textProperty().addListener((observable, oldValue, newValue) -> {
            motifArea.setStyle(newValue.trim().isEmpty() ? "-fx-border-color: red;" : "");
        });
    }
    
    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
        if (consultation != null) {
            formTitle.setText("Modifier Consultation");
            chargerDonneesConsultation();
        } else {
            formTitle.setText("Nouvelle Consultation");
        }
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    public void setPatientsList(ObservableList<Patient> patientsList) {
        this.patientsList = patientsList;
        patientCombo.setItems(patientsList);
        
        // Configurer l'affichage des patients dans la ComboBox
        patientCombo.setCellFactory(param -> new ListCell<Patient>() {
            @Override
            protected void updateItem(Patient patient, boolean empty) {
                super.updateItem(patient, empty);
                if (empty || patient == null) {
                    setText(null);
                } else {
                    setText(patient.getNom() + " " + patient.getPrenom() + " (" + patient.getNumeroSecu() + ")");
                }
            }
        });
        
        patientCombo.setButtonCell(patientCombo.getCellFactory().call(null));
        
        // Sélectionner le premier patient par défaut
        if (!patientsList.isEmpty()) {
            patientCombo.getSelectionModel().selectFirst();
        }
    }
    
    private void chargerDonneesConsultation() {
        if (consultation != null) {
            // Trouver le patient correspondant
            for (Patient patient : patientsList) {
                if (patient.getId() == consultation.getPatientId()) {
                    patientCombo.setValue(patient);
                    break;
                }
            }
            
            // Charger la date et l'heure
            LocalDateTime dateTime = consultation.getDateConsultation();
            if (dateTime != null) {
                dateConsultationPicker.setValue(dateTime.toLocalDate());
                heureSpinner.getValueFactory().setValue(dateTime.getHour());
                minuteSpinner.getValueFactory().setValue(dateTime.getMinute());
            }
            
            medecinField.setText(consultation.getMedecin());
            motifArea.setText(consultation.getMotif());
            diagnosticArea.setText(consultation.getDiagnostic());
            traitementArea.setText(consultation.getTraitement());
            observationsArea.setText(consultation.getObservations());
            prixField.setText(String.format("%.2f", consultation.getPrix()));
        }
    }
    
    @FXML
    private void enregistrer() {
        if (!validerFormulaire()) {
            return;
        }
        
        try {
            if (consultation == null) {
                // Nouvelle consultation
                consultation = new Consultation();
            }
            
            // Mettre à jour les données de la consultation
            Patient patientSelectionne = patientCombo.getValue();
            consultation.setPatientId(patientSelectionne.getId());
            
            LocalDate date = dateConsultationPicker.getValue();
            LocalTime heure = LocalTime.of(heureSpinner.getValue(), minuteSpinner.getValue());
            LocalDateTime dateTime = LocalDateTime.of(date, heure);
            consultation.setDateConsultation(dateTime);
            
            consultation.setMedecin(medecinField.getText().trim());
            consultation.setMotif(motifArea.getText().trim());
            consultation.setDiagnostic(diagnosticArea.getText().trim());
            consultation.setTraitement(traitementArea.getText().trim());
            consultation.setObservations(observationsArea.getText().trim());
            
            try {
                double prix = Double.parseDouble(prixField.getText().replace(",", "."));
                consultation.setPrix(prix);
            } catch (NumberFormatException e) {
                consultation.setPrix(0.0);
            }
            
            if (consultation.getId() == 0) {
                // Nouvelle consultation
                consultationDAO.ajouterConsultation(consultation);
                afficherSucces("Succès", "Consultation ajoutée avec succès !");
            } else {
                // Modification de la consultation
                consultationDAO.modifierConsultation(consultation);
                afficherSucces("Succès", "Consultation modifiée avec succès !");
            }
            
            // Rafraîchir les données dans la vue principale
            if (mainController != null) {
                mainController.rafraichirDonnees();
            }
            
            // Fermer la fenêtre
            stage.close();
            
        } catch (SQLException e) {
            afficherErreur("Erreur", "Impossible d'enregistrer la consultation", e.getMessage());
        }
    }
    
    @FXML
    private void annuler() {
        stage.close();
    }
    
    private boolean validerFormulaire() {
        boolean valide = true;
        
        // Réinitialiser les styles
        medecinField.setStyle("");
        motifArea.setStyle("");
        
        // Validation des champs obligatoires
        if (patientCombo.getValue() == null) {
            afficherAlerte("Patient requis", "Veuillez sélectionner un patient.");
            valide = false;
        }
        
        if (dateConsultationPicker.getValue() == null) {
            afficherAlerte("Date requise", "Veuillez sélectionner une date de consultation.");
            valide = false;
        }
        
        if (medecinField.getText().trim().isEmpty()) {
            medecinField.setStyle("-fx-border-color: red;");
            valide = false;
        }
        
        if (motifArea.getText().trim().isEmpty()) {
            motifArea.setStyle("-fx-border-color: red;");
            valide = false;
        }
        
        // Validation du prix
        try {
            double prix = Double.parseDouble(prixField.getText().replace(",", "."));
            if (prix < 0) {
                prixField.setStyle("-fx-border-color: red;");
                afficherAlerte("Prix invalide", "Le prix ne peut pas être négatif.");
                valide = false;
            }
        } catch (NumberFormatException e) {
            prixField.setStyle("-fx-border-color: red;");
            afficherAlerte("Prix invalide", "Veuillez saisir un prix valide.");
            valide = false;
        }
        
        if (!valide) {
            afficherAlerte("Validation", "Veuillez corriger les erreurs dans le formulaire.");
        }
        
        return valide;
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


package com.gestionpatients.controller;

import com.gestionpatients.dao.PatientDAO;
import com.gestionpatients.model.Patient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PatientFormController {

    @FXML private Label formTitle;
    @FXML private TextField nomField, prenomField, numeroSecuField, telephoneField, emailField;
    @FXML private DatePicker dateNaissancePicker;
    @FXML private TextArea adresseArea, antecedentsArea;
    @FXML private ComboBox<String> groupeSanguinCombo;
    
    private Patient patient;
    private PatientDAO patientDAO;
    private Stage stage;
    private MainController mainController;
    
    @FXML
    public void initialize() {
        patientDAO = new PatientDAO();
        
        // Initialiser la liste des groupes sanguins
        ObservableList<String> groupesSanguins = FXCollections.observableArrayList(
            "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"
        );
        groupeSanguinCombo.setItems(groupesSanguins);
        
        // Configurer le DatePicker
        dateNaissancePicker.setConverter(new StringConverter<LocalDate>() {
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
        
        // Validation des champs obligatoires
        nomField.textProperty().addListener((observable, oldValue, newValue) -> {
            nomField.setStyle(newValue.trim().isEmpty() ? "-fx-border-color: red;" : "");
        });
        
        prenomField.textProperty().addListener((observable, oldValue, newValue) -> {
            prenomField.setStyle(newValue.trim().isEmpty() ? "-fx-border-color: red;" : "");
        });
        
        numeroSecuField.textProperty().addListener((observable, oldValue, newValue) -> {
            numeroSecuField.setStyle(newValue.trim().isEmpty() ? "-fx-border-color: red;" : "");
        });
    }
    
    public void setPatient(Patient patient) {
        this.patient = patient;
        if (patient != null) {
            formTitle.setText("Modifier Patient");
            chargerDonneesPatient();
        } else {
            formTitle.setText("Nouveau Patient");
        }
    }
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    private void chargerDonneesPatient() {
        if (patient != null) {
            nomField.setText(patient.getNom());
            prenomField.setText(patient.getPrenom());
            numeroSecuField.setText(patient.getNumeroSecu());
            dateNaissancePicker.setValue(patient.getDateNaissance());
            adresseArea.setText(patient.getAdresse());
            telephoneField.setText(patient.getTelephone());
            emailField.setText(patient.getEmail());
            groupeSanguinCombo.setValue(patient.getGroupeSanguin());
            antecedentsArea.setText(patient.getAntecedents());
        }
    }
    
    @FXML
    private void enregistrer() {
        if (!validerFormulaire()) {
            return;
        }
        
        try {
            if (patient == null) {
                // Nouveau patient
                patient = new Patient();
            }
            
            // Mettre à jour les données du patient
            patient.setNom(nomField.getText().trim());
            patient.setPrenom(prenomField.getText().trim());
            patient.setNumeroSecu(numeroSecuField.getText().trim());
            patient.setDateNaissance(dateNaissancePicker.getValue());
            patient.setAdresse(adresseArea.getText().trim());
            patient.setTelephone(telephoneField.getText().trim());
            patient.setEmail(emailField.getText().trim());
            patient.setGroupeSanguin(groupeSanguinCombo.getValue());
            patient.setAntecedents(antecedentsArea.getText().trim());
            
            if (patient.getId() == 0) {
                // Nouveau patient
                patientDAO.ajouterPatient(patient);
                afficherSucces("Succès", "Patient ajouté avec succès !");
            } else {
                // Modification du patient
                patientDAO.modifierPatient(patient);
                afficherSucces("Succès", "Patient modifié avec succès !");
            }
            
            // Rafraîchir les données dans la vue principale
            if (mainController != null) {
                mainController.rafraichirDonnees();
            }
            
            // Fermer la fenêtre
            stage.close();
            
        } catch (SQLException e) {
            afficherErreur("Erreur", "Impossible d'enregistrer le patient", e.getMessage());
        }
    }
    
    @FXML
    private void annuler() {
        stage.close();
    }
    
    private boolean validerFormulaire() {
        boolean valide = true;
        
        // Réinitialiser les styles
        nomField.setStyle("");
        prenomField.setStyle("");
        numeroSecuField.setStyle("");
        
        // Validation des champs obligatoires
        if (nomField.getText().trim().isEmpty()) {
            nomField.setStyle("-fx-border-color: red;");
            valide = false;
        }
        
        if (prenomField.getText().trim().isEmpty()) {
            prenomField.setStyle("-fx-border-color: red;");
            valide = false;
        }
        
        if (numeroSecuField.getText().trim().isEmpty()) {
            numeroSecuField.setStyle("-fx-border-color: red;");
            valide = false;
        }
        
        // Validation du numéro de sécurité sociale (15 chiffres)
        String numeroSecu = numeroSecuField.getText().trim();
        if (!numeroSecu.matches("\\d{15}")) {
            numeroSecuField.setStyle("-fx-border-color: red;");
            afficherAlerte("Format invalide", "Le numéro de sécurité sociale doit contenir exactement 15 chiffres.");
            valide = false;
        }
        
        // Validation de l'email si renseigné
        String email = emailField.getText().trim();
        if (!email.isEmpty() && !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            emailField.setStyle("-fx-border-color: red;");
            afficherAlerte("Email invalide", "Veuillez saisir une adresse email valide.");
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


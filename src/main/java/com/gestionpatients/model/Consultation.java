package com.gestionpatients.model;

import javafx.beans.property.*;

import java.time.LocalDateTime;

public class Consultation {
    private final IntegerProperty id;
    private final IntegerProperty patientId;
    private final ObjectProperty<LocalDateTime> dateConsultation;
    private final StringProperty motif;
    private final StringProperty diagnostic;
    private final StringProperty traitement;
    private final StringProperty observations;
    private final StringProperty medecin;
    private final DoubleProperty prix;

    public Consultation() {
        this.id = new SimpleIntegerProperty();
        this.patientId = new SimpleIntegerProperty();
        this.dateConsultation = new SimpleObjectProperty<>();
        this.motif = new SimpleStringProperty();
        this.diagnostic = new SimpleStringProperty();
        this.traitement = new SimpleStringProperty();
        this.observations = new SimpleStringProperty();
        this.medecin = new SimpleStringProperty();
        this.prix = new SimpleDoubleProperty();
    }

    public Consultation(int id, int patientId, LocalDateTime dateConsultation, String motif,
                       String diagnostic, String traitement, String observations, String medecin, double prix) {
        this.id = new SimpleIntegerProperty(id);
        this.patientId = new SimpleIntegerProperty(patientId);
        this.dateConsultation = new SimpleObjectProperty<>(dateConsultation);
        this.motif = new SimpleStringProperty(motif);
        this.diagnostic = new SimpleStringProperty(diagnostic);
        this.traitement = new SimpleStringProperty(traitement);
        this.observations = new SimpleStringProperty(observations);
        this.medecin = new SimpleStringProperty(medecin);
        this.prix = new SimpleDoubleProperty(prix);
    }

    // Getters et Setters pour les propriétés
    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public int getPatientId() { return patientId.get(); }
    public IntegerProperty patientIdProperty() { return patientId; }
    public void setPatientId(int patientId) { this.patientId.set(patientId); }

    public LocalDateTime getDateConsultation() { return dateConsultation.get(); }
    public ObjectProperty<LocalDateTime> dateConsultationProperty() { return dateConsultation; }
    public void setDateConsultation(LocalDateTime dateConsultation) { this.dateConsultation.set(dateConsultation); }

    public String getMotif() { return motif.get(); }
    public StringProperty motifProperty() { return motif; }
    public void setMotif(String motif) { this.motif.set(motif); }

    public String getDiagnostic() { return diagnostic.get(); }
    public StringProperty diagnosticProperty() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic.set(diagnostic); }

    public String getTraitement() { return traitement.get(); }
    public StringProperty traitementProperty() { return traitement; }
    public void setTraitement(String traitement) { this.traitement.set(traitement); }

    public String getObservations() { return observations.get(); }
    public StringProperty observationsProperty() { return observations; }
    public void setObservations(String observations) { this.observations.set(observations); }

    public String getMedecin() { return medecin.get(); }
    public StringProperty medecinProperty() { return medecin; }
    public void setMedecin(String medecin) { this.medecin.set(medecin); }

    public double getPrix() { return prix.get(); }
    public DoubleProperty prixProperty() { return prix; }
    public void setPrix(double prix) { this.prix.set(prix); }

    @Override
    public String toString() {
        return "Consultation du " + dateConsultation.get() + " - " + motif.get();
    }
}


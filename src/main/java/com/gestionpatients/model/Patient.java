package com.gestionpatients.model;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Patient {
    private final IntegerProperty id;
    private final StringProperty nom;
    private final StringProperty prenom;
    private final StringProperty numeroSecu;
    private final ObjectProperty<LocalDate> dateNaissance;
    private final StringProperty adresse;
    private final StringProperty telephone;
    private final StringProperty email;
    private final StringProperty groupeSanguin;
    private final StringProperty antecedents;

    public Patient() {
        this.id = new SimpleIntegerProperty();
        this.nom = new SimpleStringProperty();
        this.prenom = new SimpleStringProperty();
        this.numeroSecu = new SimpleStringProperty();
        this.dateNaissance = new SimpleObjectProperty<>();
        this.adresse = new SimpleStringProperty();
        this.telephone = new SimpleStringProperty();
        this.email = new SimpleStringProperty();
        this.groupeSanguin = new SimpleStringProperty();
        this.antecedents = new SimpleStringProperty();
    }

    public Patient(int id, String nom, String prenom, String numeroSecu, LocalDate dateNaissance,
                   String adresse, String telephone, String email, String groupeSanguin, String antecedents) {
        this.id = new SimpleIntegerProperty(id);
        this.nom = new SimpleStringProperty(nom);
        this.prenom = new SimpleStringProperty(prenom);
        this.numeroSecu = new SimpleStringProperty(numeroSecu);
        this.dateNaissance = new SimpleObjectProperty<>(dateNaissance);
        this.adresse = new SimpleStringProperty(adresse);
        this.telephone = new SimpleStringProperty(telephone);
        this.email = new SimpleStringProperty(email);
        this.groupeSanguin = new SimpleStringProperty(groupeSanguin);
        this.antecedents = new SimpleStringProperty(antecedents);
    }

    // Getters et Setters pour les propriétés
    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }
    public void setId(int id) { this.id.set(id); }

    public String getNom() { return nom.get(); }
    public StringProperty nomProperty() { return nom; }
    public void setNom(String nom) { this.nom.set(nom); }

    public String getPrenom() { return prenom.get(); }
    public StringProperty prenomProperty() { return prenom; }
    public void setPrenom(String prenom) { this.prenom.set(prenom); }

    public String getNumeroSecu() { return numeroSecu.get(); }
    public StringProperty numeroSecuProperty() { return numeroSecu; }
    public void setNumeroSecu(String numeroSecu) { this.numeroSecu.set(numeroSecu); }

    public LocalDate getDateNaissance() { return dateNaissance.get(); }
    public ObjectProperty<LocalDate> dateNaissanceProperty() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance.set(dateNaissance); }

    public String getAdresse() { return adresse.get(); }
    public StringProperty adresseProperty() { return adresse; }
    public void setAdresse(String adresse) { this.adresse.set(adresse); }

    public String getTelephone() { return telephone.get(); }
    public StringProperty telephoneProperty() { return telephone; }
    public void setTelephone(String telephone) { this.telephone.set(telephone); }

    public String getEmail() { return email.get(); }
    public StringProperty emailProperty() { return email; }
    public void setEmail(String email) { this.email.set(email); }

    public String getGroupeSanguin() { return groupeSanguin.get(); }
    public StringProperty groupeSanguinProperty() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) { this.groupeSanguin.set(groupeSanguin); }

    public String getAntecedents() { return antecedents.get(); }
    public StringProperty antecedentsProperty() { return antecedents; }
    public void setAntecedents(String antecedents) { this.antecedents.set(antecedents); }

    @Override
    public String toString() {
        return nom.get() + " " + prenom.get();
    }
}


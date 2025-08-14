package com.gestionpatients.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:gestion_patients.db";
    private static DatabaseManager instance;
    private Connection connection;

    private DatabaseManager() {
        initializeDatabase();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);
        }
        return connection;
    }

    private void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Création de la table patients
            String createPatientsTable = """
                CREATE TABLE IF NOT EXISTS patients (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nom TEXT NOT NULL,
                    prenom TEXT NOT NULL,
                    numeroSecu TEXT UNIQUE NOT NULL,
                    dateNaissance TEXT,
                    adresse TEXT,
                    telephone TEXT,
                    email TEXT,
                    groupeSanguin TEXT,
                    antecedents TEXT
                )
                """;

            // Création de la table consultations
            String createConsultationsTable = """
                CREATE TABLE IF NOT EXISTS consultations (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patientId INTEGER NOT NULL,
                    dateConsultation TEXT NOT NULL,
                    motif TEXT,
                    diagnostic TEXT,
                    traitement TEXT,
                    observations TEXT,
                    medecin TEXT,
                    prix REAL DEFAULT 0.0,
                    FOREIGN KEY (patientId) REFERENCES patients (id)
                )
                """;

            stmt.execute(createPatientsTable);
            stmt.execute(createConsultationsTable);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


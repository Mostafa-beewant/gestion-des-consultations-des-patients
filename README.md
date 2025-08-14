# 🏥 Application de Gestion des Consultations des Patients

Une application JavaFX moderne et intuitive pour gérer les patients et leurs consultations médicales.

## ✨ Fonctionnalités

### 👥 Gestion des Patients
- **Ajout** de nouveaux patients avec informations complètes
- **Modification** des données existantes
- **Suppression** de patients
- **Recherche** par nom, prénom ou numéro de sécurité sociale
- **Validation** des données (numéro de sécurité sociale, email, etc.)

### 🏥 Gestion des Consultations
- **Création** de nouvelles consultations
- **Modification** des consultations existantes
- **Suppression** de consultations
- **Recherche** par motif, diagnostic ou médecin
- **Association** automatique avec les patients

### 📊 Statistiques
- **Nombre total** de patients
- **Nombre total** de consultations
- **Chiffre d'affaires** des consultations

## 🛠️ Technologies Utilisées

- **Java 17** - Langage de programmation
- **JavaFX 17** - Interface utilisateur graphique
- **SQLite** - Base de données légère et portable
- **Maven** - Gestion des dépendances et build
- **CSS** - Styles et design moderne

## 📋 Prérequis

- **Java 17** ou supérieur
- **Maven 3.6** ou supérieur
- **Git** (optionnel, pour cloner le projet)

## 🚀 Installation et Lancement

### 1. Cloner le projet
```bash
git clone <url-du-repo>
cd "Gestion patients JAVAFX"
```

### 2. Compiler le projet
```bash
mvn clean compile
```

### 3. Lancer l'application
```bash
mvn javafx:run
```

### Alternative : Exécuter directement
```bash
mvn clean package
java -jar target/gestion-consultations-1.0.0.jar
```

## 🗄️ Structure de la Base de Données

L'application utilise SQLite avec deux tables principales :

### Table `patients`
- `id` - Identifiant unique (auto-incrémenté)
- `nom` - Nom de famille
- `prenom` - Prénom
- `numeroSecu` - Numéro de sécurité sociale (15 chiffres)
- `dateNaissance` - Date de naissance
- `adresse` - Adresse complète
- `telephone` - Numéro de téléphone
- `email` - Adresse email
- `groupeSanguin` - Groupe sanguin (A+, B-, etc.)
- `antecedents` - Antécédents médicaux

### Table `consultations`
- `id` - Identifiant unique (auto-incrémenté)
- `patientId` - Référence vers le patient
- `dateConsultation` - Date et heure de la consultation
- `motif` - Motif de la consultation
- `diagnostic` - Diagnostic établi
- `traitement` - Traitement prescrit
- `observations` - Observations complémentaires
- `medecin` - Nom du médecin
- `prix` - Prix de la consultation

## 🎨 Interface Utilisateur

### Design Moderne
- **Interface intuitive** avec onglets organisés
- **Couleurs cohérentes** et design professionnel
- **Responsive** et adaptatif
- **Icônes** pour une meilleure lisibilité

### Navigation
- **Onglet Patients** : Gestion complète des patients
- **Onglet Consultations** : Gestion des consultations
- **Onglet Statistiques** : Vue d'ensemble des données

## 🔧 Configuration

### Fichier de configuration Maven
Le projet est configuré avec Maven et inclut :
- **JavaFX Maven Plugin** pour le lancement
- **Dépendances** JavaFX et SQLite
- **Configuration** Java 17

### Personnalisation
Vous pouvez modifier :
- **Couleurs** dans `src/main/resources/css/styles.css`
- **Disposition** dans les fichiers FXML
- **Logique métier** dans les contrôleurs

## 📱 Utilisation

### Ajouter un Patient
1. Cliquer sur "➕ Nouveau Patient"
2. Remplir les champs obligatoires (nom, prénom, numéro de sécurité sociale)
3. Remplir les champs optionnels
4. Cliquer sur "💾 Enregistrer"

### Créer une Consultation
1. S'assurer qu'au moins un patient existe
2. Cliquer sur "➕ Nouvelle Consultation"
3. Sélectionner le patient
4. Remplir la date, l'heure et les informations médicales
5. Cliquer sur "💾 Enregistrer"

### Rechercher
- Utiliser les champs de recherche dans chaque onglet
- La recherche se fait en temps réel
- Cliquer sur "🔍 Rechercher" pour lancer la recherche

## 🐛 Dépannage

### Problèmes Courants

#### Erreur JavaFX
```
Error: JavaFX runtime components are missing
```
**Solution** : Vérifier que Java 17+ est installé et utiliser `mvn javafx:run`

#### Erreur de base de données
```
SQLite database error
```
**Solution** : Vérifier les permissions d'écriture dans le répertoire

#### Interface non chargée
```
FXML loading error
```
**Solution** : Vérifier que tous les fichiers FXML sont présents

### Logs
L'application affiche les erreurs dans des boîtes de dialogue. Pour plus de détails, vérifier la console.

## 🔒 Sécurité et Données

- **Base locale** : Les données sont stockées localement en SQLite
- **Validation** : Toutes les entrées sont validées côté client
- **Sauvegarde** : Penser à sauvegarder le fichier `gestion_patients.db`

## 📈 Améliorations Futures

- **Export** des données (PDF, Excel)
- **Sauvegarde** automatique
- **Authentification** utilisateur
- **Historique** des modifications
- **Rapports** détaillés
- **Synchronisation** cloud

## 🤝 Contribution

Pour contribuer au projet :
1. Fork le projet
2. Créer une branche pour votre fonctionnalité
3. Commiter vos changements
4. Pousser vers la branche
5. Ouvrir une Pull Request

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## 📞 Support

Pour toute question ou problème :
- Ouvrir une issue sur GitHub
- Contacter l'équipe de développement

---

**Développé avec ❤️ en JavaFX**


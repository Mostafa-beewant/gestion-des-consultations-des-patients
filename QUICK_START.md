# 🚀 Guide Rapide - Gestion des Consultations Patients

## ⚡ **Démarrage Ultra-Rapide**

### 1. **Initialiser la base de données**
```bash
./init-db.sh
```

### 2. **Lancer l'application (choisir une méthode)**
```bash
# ✅ Méthode recommandée (JAR optimisé avec toutes les dépendances)
./run-jar.sh

# ✅ Méthode simple (JAR avec options minimales)
./run-simple.sh

# ✅ Alternative (Maven optimisé)
./run-maven-fixed.sh

# ⚠️ Méthode standard (peut planter sur macOS)
./run.sh
```

## 🔧 **Résolution des problèmes macOS**

**Si l'application plante avec `NSInternalInconsistencyException` :**
- **Utilisez `./run-jar.sh`** - inclut toutes les options JVM nécessaires
- **Ou `./run-simple.sh`** - version simple avec options de base
- **Ou `./run-maven-fixed.sh`** - version Maven avec options optimisées

## 📁 **Structure du projet**
```
Gestion patients JAVAFX/
├── run-jar.sh              # 🚀 Lancement JAR optimisé macOS (RECOMMANDÉ)
├── run-simple.sh            # 🔧 JAR avec options minimales
├── run-maven-fixed.sh       # 🔧 Maven avec options JVM
├── run.sh                   # ⚠️ Lancement standard
├── init-db.sh               # 🗄️ Initialisation BDD
└── README.md                # 📚 Documentation complète
```

## 🎯 **Fonctionnalités principales**
- **Patients** : Ajouter, modifier, supprimer, rechercher
- **Consultations** : Gestion complète des rendez-vous
- **Statistiques** : Vue d'ensemble des données
- **Base SQLite** : Données persistantes locales

## 💡 **Commandes utiles**
```bash
# Compiler le projet
mvn clean compile

# Créer un JAR exécutable avec toutes les dépendances
mvn clean package

# Lancer avec Maven (si problèmes)
mvn javafx:run

# Vérifier la version Java
java -version

# Vérifier Maven
mvn -version
```

## 🆘 **Dépannage rapide**

| Problème | Solution |
|----------|----------|
| **Application plante** | Utilisez `./run-jar.sh` |
| **Erreur FXML** | Vérifiez la compilation |
| **Base vide** | Lancez `./init-db.sh` |
| **Maven non trouvé** | `brew install maven` |
| **JAR non exécutable** | `mvn clean package` (crée un JAR fat) |

## 🎯 **Avantages du JAR optimisé**

- **Autonome** : Inclut toutes les dépendances JavaFX
- **Portable** : Fonctionne sur n'importe quel système avec Java 17+
- **Stable** : Résout les problèmes de compatibilité macOS
- **Performant** : Options JVM optimisées pour l'interface graphique

## 🎉 **C'est tout !**

L'application est maintenant **100% fonctionnelle** sur macOS avec les scripts optimisés et le JAR autonome ! 🏥✨

**Utilisez `./run-jar.sh` pour un lancement sans problème !**

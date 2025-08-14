#!/bin/bash

# Script d'initialisation de la base de données avec des données d'exemple
echo "🏥 Initialisation de la base de données avec des données d'exemple..."

# Vérifier que Java est installé
if ! command -v java &> /dev/null; then
    echo "❌ Java n'est pas installé. Veuillez installer Java 17 ou supérieur."
    exit 1
fi

# Vérifier que Maven est installé
if ! command -v maven &> /dev/null; then
    echo "❌ Maven n'est pas installé. Veuillez installer Maven."
    exit 1
fi

echo "✅ Java et Maven sont installés"
echo "🔧 Compilation du projet..."

# Compiler le projet
mvn clean compile

if [ $? -eq 0 ]; then
    echo "✅ Compilation réussie"
    echo "🗄️ Initialisation de la base de données..."
    
    # Exécuter la classe DataInitializer
    mvn exec:java -Dexec.mainClass="com.gestionpatients.util.DataInitializer"
    
    if [ $? -eq 0 ]; then
        echo "✅ Base de données initialisée avec succès !"
        echo "🚀 Vous pouvez maintenant lancer l'application avec : ./run.sh"
    else
        echo "❌ Erreur lors de l'initialisation de la base de données"
        exit 1
    fi
else
    echo "❌ Erreur lors de la compilation"
    exit 1
fi

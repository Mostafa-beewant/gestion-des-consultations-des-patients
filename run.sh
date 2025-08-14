#!/bin/bash

# Script de lancement de l'application de gestion des consultations
echo "🏥 Lancement de l'application de gestion des consultations..."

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
    echo "🚀 Lancement de l'application..."
    
    # Lancer l'application
    mvn javafx:run
else
    echo "❌ Erreur lors de la compilation"
    exit 1
fi

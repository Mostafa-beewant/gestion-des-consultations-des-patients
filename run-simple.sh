#!/bin/bash

# Script de lancement simple avec options JVM minimales
# Alternative pour macOS

echo "🏥 Lancement simple de l'application..."
echo "📱 Options JVM minimales pour macOS"

# Vérifier que le JAR existe
if [ ! -f "target/gestion-consultations-1.0.0.jar" ]; then
    echo "❌ JAR non trouvé. Compilation nécessaire..."
    echo "🔨 Compilation en cours..."
    mvn clean package
    if [ $? -ne 0 ]; then
        echo "❌ Échec de la compilation"
        exit 1
    fi
fi

# Options JVM minimales
JVM_OPTS="-Dprism.order=sw"
JVM_OPTS="$JVM_OPTS -Djava.awt.headless=false"

echo "🚀 Lancement avec options JVM : $JVM_OPTS"
echo "⏳ Patientez, l'application se lance..."

# Lancer l'application
java $JVM_OPTS -jar target/gestion-consultations-1.0.0.jar

if [ $? -eq 0 ]; then
    echo "✅ Application fermée normalement"
else
    echo "❌ Erreur lors de l'exécution"
    echo "💡 Essayez le script complet : ./run-jar.sh"
fi

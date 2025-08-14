#!/bin/bash

# Script de lancement de l'application JAR avec options JVM optimisées pour macOS
# Résout les problèmes de compatibilité JavaFX sur macOS 14.4+

echo "🏥 Lancement de l'application de gestion des consultations..."
echo "📱 Version JAR avec options JVM optimisées pour macOS"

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

# Options JVM simplifiées et correctes pour macOS
JVM_OPTS="--enable-native-access=ALL-UNNAMED"
JVM_OPTS="$JVM_OPTS -Dprism.order=sw"
JVM_OPTS="$JVM_OPTS -Djava.awt.headless=false"
JVM_OPTS="$JVM_OPTS -Djavafx.verbose=true"

echo "🚀 Lancement avec options JVM : $JVM_OPTS"
echo "⏳ Patientez, l'application se lance..."

# Lancer l'application
java $JVM_OPTS -jar target/gestion-consultations-1.0.0.jar

if [ $? -eq 0 ]; then
    echo "✅ Application fermée normalement"
else
    echo "❌ Erreur lors de l'exécution"
    echo "💡 Essayez de redémarrer le terminal ou de vérifier la version Java"
fi

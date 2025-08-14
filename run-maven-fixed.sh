#!/bin/bash

# Script de lancement Maven avec options JVM pour résoudre les problèmes macOS
# Alternative au script JAR direct

echo "🏥 Lancement de l'application via Maven avec options JVM..."
echo "📱 Version optimisée pour macOS 14.4+"

# Options JVM pour résoudre les problèmes de compatibilité
export MAVEN_OPTS="--enable-native-access=ALL-UNNAMED"
export MAVEN_OPTS="$MAVEN_OPTS --add-opens=javafx.graphics/javafx.scene=ALL-UNNAMED"
export MAVEN_OPTS="$MAVEN_OPTS --add-opens=javafx.controls/javafx.scene.control=ALL-UNNAMED"
export MAVEN_OPTS="$MAVEN_OPTS --add-opens=javafx.base/javafx.collections=ALL-UNNAMED"
export MAVEN_OPTS="$MAVEN_OPTS -Dprism.order=sw"
export MAVEN_OPTS="$MAVEN_OPTS -Djava.awt.headless=false"

echo "🚀 Options JVM configurées : $MAVEN_OPTS"
echo "⏳ Lancement via Maven..."

# Lancer avec Maven
mvn javafx:run

if [ $? -eq 0 ]; then
    echo "✅ Application fermée normalement"
else
    echo "❌ Erreur lors de l'exécution"
    echo "💡 Essayez le script JAR alternatif : ./run-jar.sh"
fi

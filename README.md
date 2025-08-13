# Calculs Électriques

Un projet Java pour effectuer des calculs électriques de dimensionnement de sections de conducteurs.

## Description

Ce projet implémente une classe `CalculSection` qui permet de calculer :
- La résistance d'un conducteur en fonction de la température
- La chute de tension dans un conducteur
- La puissance dissipée par effet Joule
- La section minimale requise pour une chute de tension donnée
- L'intensité maximale admissible
- Le pourcentage de chute de tension

## Fonctionnalités

### Calculs disponibles
- **Résistance** : R = ρ × (L / S) × (1 + α × (T - 20))
- **Chute de tension** : ΔU = R × I
- **Puissance dissipée** : P = R × I²
- **Puissance totale** : P = U × I
- **Section minimale** : S = ρ × L × I / ΔU
- **Pourcentage de chute de tension** : (ΔU / U) × 100

### Paramètres pris en compte
- Section du conducteur (mm²)
- Longueur du conducteur (m)
- Intensité du courant (A)
- Température ambiante (°C)
- Tension d'alimentation (V)
- Type de conducteur (cuivre par défaut)

## Structure du projet

```
src/
├── controller/
│   └── Connection.java
├── interfaces/
│   └── Calculs.java
├── model/
│   └── CalculSection.java
└── vue/
    └── FenetreMain.java
```

## Utilisation

### Exemple basique

```java
CalculSection calcul = new CalculSection();

// Configuration des paramètres
calcul.setSection(2.5);     // 2.5 mm²
calcul.setLongueur(50);     // 50 mètres
calcul.setIntensite(16);    // 16 ampères
calcul.setTemperature(30);  // 30°C
calcul.setTension(230);     // 230V

// Effectuer les calculs
calcul.effectuerTousLesCalculs();

// Afficher les résultats
System.out.println(calcul.toString());
System.out.println("Chute de tension: " + calcul.calculerChuteDetension() + " V");
System.out.println("Puissance dissipée: " + calcul.calculerPuissanceDissipee() + " W");
```

### Calcul de section minimale

```java
// Pour une chute de tension maximale de 3%
double chuteDetensionMax = calcul.getTension() * 0.03;
double sectionMin = calcul.calculerSectionMinimale(chuteDetensionMax);
System.out.println("Section minimale requise: " + sectionMin + " mm²");
```

## Validation des données

Le projet inclut une validation complète des paramètres d'entrée :
- Section : 0 < section ≤ 1000 mm²
- Longueur : 0.1 m ≤ longueur ≤ 1000 m
- Intensité : 0.001 A ≤ intensité ≤ 1000 A
- Température : -40°C ≤ température ≤ 100°C
- Tension : 0 < tension ≤ 1000V

## Constantes physiques

- **Résistivité du cuivre à 20°C** : 0.0172 Ω·mm²/m
- **Coefficient de température du cuivre** : 0.004 /°C

## Compilation et exécution

### Compilation
```bash
javac -d bin src/model/CalculSection.java
```

### Exécution
```bash
java -cp bin model.CalculSection$Main
```

## Auteur

Projet développé dans le cadre d'un cours Java Spring Boot.

## Licence

Ce projet est à des fins éducatives.
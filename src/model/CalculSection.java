package model;

public class CalculSection {

	private double section;
	private double longueur;
	private double intensite;
	private double temperature;
	private double resistance;
	private double tension;
	private double puissance;
	private double puissanceActive;
	private double puissanceReactive;
	
	// Constantes pour les calculs
	private static final double RESISTIVITE_CUIVRE_20C = 0.0172; // Ohm.mm²/m à 20°C
	private static final double COEFFICIENT_TEMP_CUIVRE = 0.004; // 1/°C
	
	// Empty constructor
	public CalculSection( ) {
		this.section = 0.0;
		this.longueur = 0.0;
		this.intensite = 0.0;
		this.temperature = 20.0; // Default temperature in Celsius
		this.resistance = 0.0;
		this.tension = 230.0; // Default tension in Volts
		this.puissance = 0.0;
		this.puissanceActive = 0.0;
		this.puissanceReactive = 0.0;
	}
	
	// Constructor with parameters
	public CalculSection(double section, double longueur, double intensite, double temperature, double tension) {
		this.setSection(section);
		this.setLongueur(longueur);
		this.setIntensite(intensite);
		this.setTemperature(temperature);
		this.setTension(tension);
		this.resistance = 0.0;
		this.puissance = 0.0;
		this.puissanceActive = 0.0;
		this.puissanceReactive = 0.0;
	}
	
	public double getSection() {
		return section;
	}

	public void setSection(double section) {
		if (section <= 0) {
			throw new IllegalArgumentException("La section ne peut pas être négative ou nulle");
		}
		if (section > 1000) {
			throw new IllegalArgumentException("La section ne peut pas dépasser 1000 mm²");
		}
		this.section = section;
	}

	public double getLongueur() {
		return longueur;
	}
	
	private void validateLongueur(double longueur) {
		if (longueur < 0) {
			throw new IllegalArgumentException("Longueur ne peut pas être négative");
		}
		if (longueur == 0) {
			throw new IllegalArgumentException("Longueur ne peut pas être nulle");
		}
		if (longueur > 1000) {
			throw new IllegalArgumentException("Longueur ne peut pas dépasser 1000 mètres");
		}
		if (longueur < 0.1) {
			throw new IllegalArgumentException("Longueur ne peut pas être inférieure à 0.1 mètre");
		}
	}

	public void setLongueur(double longueur) {
		validateLongueur(longueur);
		this.longueur = longueur;
	}

	public double getIntensite() {
		return intensite;
	}
	
	private void validateIntensite(double intensite) {
		if (intensite < 0) {
			throw new IllegalArgumentException("Intensité ne peut pas être négative");
		}
		if (intensite == 0) {
			throw new IllegalArgumentException("Intensité ne peut pas être nulle");
		}
		if (intensite > 1000) {
			throw new IllegalArgumentException("Intensité ne peut pas dépasser 1000 A");
		}
		if (intensite < 0.001) {
			throw new IllegalArgumentException("Intensité ne peut pas être inférieure à 0.001 A");
		}
	}

	public void setIntensite(double intensite) {
		validateIntensite(intensite);
		this.intensite = intensite;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		if (temperature < -40 || temperature > 100) {
			throw new IllegalArgumentException("Température doit être entre -40°C et 100°C");
		}
		this.temperature = temperature;
	}

	public double getResistance() {
		return resistance;
	}

	public void setResistance(double resistance) {
		if (resistance < 0) {
			throw new IllegalArgumentException("La résistance ne peut pas être négative");
		}
		this.resistance = resistance;
	}

	public double getTension() {
		return tension;
	}

	public void setTension(double tension) {
		if (tension <= 0) {
			throw new IllegalArgumentException("La tension doit être positive");
		}
		if (tension > 1000) {
			throw new IllegalArgumentException("La tension ne peut pas dépasser 1000V");
		}
		this.tension = tension;
	}

	public double getPuissance() {
		return puissance;
	}

	public void setPuissance(double puissance) {
		if (puissance < 0) {
			throw new IllegalArgumentException("La puissance ne peut pas être négative");
		}
		this.puissance = puissance;
	}

	public double getPuissanceActive() {
		return puissanceActive;
	}

	public void setPuissanceActive(double puissanceActive) {
		if (puissanceActive < 0) {
			throw new IllegalArgumentException("La puissance active ne peut pas être négative");
		}
		this.puissanceActive = puissanceActive;
	}

	public double getPuissanceReactive() {
		return puissanceReactive;
	}

	public void setPuissanceReactive(double puissanceReactive) {
		this.puissanceReactive = puissanceReactive;
	}
	
	// Méthodes de calcul électriques
	
	/**
	 * Calcule la résistance du conducteur en fonction de la température
	 * R = ρ × (L / S) × (1 + α × (T - 20))
	 */
	public double calculerResistance() {
		if (longueur == 0 || section == 0) {
			throw new IllegalStateException("Longueur et section doivent être définies pour calculer la résistance");
		}
		
		double resistiviteTemperature = RESISTIVITE_CUIVRE_20C * (1 + COEFFICIENT_TEMP_CUIVRE * (temperature - 20));
		this.resistance = resistiviteTemperature * (longueur / section);
		return this.resistance;
	}
	
	/**
	 * Calcule la chute de tension
	 * ΔU = R × I
	 */
	public double calculerChuteDetension() {
		if (resistance == 0) {
			calculerResistance();
		}
		if (intensite == 0) {
			throw new IllegalStateException("L'intensité doit être définie pour calculer la chute de tension");
		}
		
		return resistance * intensite;
	}
	
	/**
	 * Calcule la puissance dissipée par effet Joule
	 * P = R × I²
	 */
	public double calculerPuissanceDissipee() {
		if (resistance == 0) {
			calculerResistance();
		}
		if (intensite == 0) {
			throw new IllegalStateException("L'intensité doit être définie pour calculer la puissance dissipée");
		}
		
		return resistance * intensite * intensite;
	}
	
	/**
	 * Calcule la puissance totale
	 * P = U × I
	 */
	public double calculerPuissanceTotale() {
		if (tension == 0 || intensite == 0) {
			throw new IllegalStateException("Tension et intensité doivent être définies pour calculer la puissance totale");
		}
		
		this.puissance = tension * intensite;
		return this.puissance;
	}
	
	/**
	 * Calcule la section minimale requise pour une chute de tension donnée
	 * S = ρ × L × I / ΔU
	 */
	public double calculerSectionMinimale(double chuteDetensionMax) {
		if (longueur == 0 || intensite == 0 || chuteDetensionMax <= 0) {
			throw new IllegalArgumentException("Longueur, intensité et chute de tension maximale doivent être positives");
		}
		
		double resistiviteTemperature = RESISTIVITE_CUIVRE_20C * (1 + COEFFICIENT_TEMP_CUIVRE * (temperature - 20));
		return (resistiviteTemperature * longueur * intensite) / chuteDetensionMax;
	}
	
	/**
	 * Calcule l'intensité maximale admissible pour une section donnée
	 */
	public double calculerIntensiteMaximale(double chuteDetensionMax) {
		if (longueur == 0 || section == 0 || chuteDetensionMax <= 0) {
			throw new IllegalArgumentException("Longueur, section et chute de tension maximale doivent être positives");
		}
		
		double resistiviteTemperature = RESISTIVITE_CUIVRE_20C * (1 + COEFFICIENT_TEMP_CUIVRE * (temperature - 20));
		double resistance = resistiviteTemperature * (longueur / section);
		return chuteDetensionMax / resistance;
	}
	
	/**
	 * Calcule le pourcentage de chute de tension
	 */
	public double calculerPourcentageChuteDetension() {
		double chuteDetension = calculerChuteDetension();
		return (chuteDetension / tension) * 100;
	}
	
	// Méthode pour effectuer tous les calculs
	public void effectuerTousLesCalculs() {
		calculerResistance();
		calculerPuissanceTotale();
		this.puissanceActive = this.puissance; // Assumant un facteur de puissance de 1
		this.puissanceReactive = 0; // Pas de puissance réactive en continu
	}
	
	// Méthode toString pour affichage
	@Override
	public String toString() {
		return String.format(
			"CalculSection [section=%.2f mm², longueur=%.2f m, intensité=%.2f A, " +
			"température=%.1f°C, résistance=%.6f Ω, tension=%.1f V, " +
			"puissance=%.2f W, chute de tension=%.2f V (%.2f%%)]",
			section, longueur, intensite, temperature, resistance, tension,
			puissance, calculerChuteDetension(), calculerPourcentageChuteDetension()
		);
	}

	// Inner class with main method
	public static class Main {
		public static void main(String[] args) {
			// Exemple d'utilisation
			try {
				CalculSection calcul = new CalculSection();
				
				// Configuration des paramètres
				calcul.setSection(2.5); // 2.5 mm²
				calcul.setLongueur(50); // 50 mètres
				calcul.setIntensite(16); // 16 ampères
				calcul.setTemperature(30); // 30°C
				calcul.setTension(230); // 230V
				
				// Effectuer les calculs
				calcul.effectuerTousLesCalculs();
				
				// Afficher les résultats
				System.out.println("=== Calculs Électriques ===");
				System.out.println(calcul.toString());
				System.out.println("Résistance calculée: " + String.format("%.6f Ω", calcul.getResistance()));
				System.out.println("Chute de tension: " + String.format("%.2f V", calcul.calculerChuteDetension()));
				System.out.println("Puissance dissipée: " + String.format("%.2f W", calcul.calculerPuissanceDissipee()));
				
				// Calcul de section minimale pour 3% de chute de tension
				double chuteDetensionMax = calcul.getTension() * 0.03; // 3% de la tension
				double sectionMin = calcul.calculerSectionMinimale(chuteDetensionMax);
				System.out.println("Section minimale pour 3% de chute: " + String.format("%.2f mm²", sectionMin));
				
			} catch (IllegalArgumentException e) {
				System.err.println("Erreur de paramètre: " + e.getMessage());
			} catch (IllegalStateException e) {
				System.err.println("Erreur d'état: " + e.getMessage());
			}
		}
	}
}
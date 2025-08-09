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
	public double getSection() {
		return section;
	}

	public void setSection(double section) {
		this.section = section;
	}

	public double getLongueur(double longueur) {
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
		if (longueur > 100) {
			throw new IllegalArgumentException("Longueur ne peut pas dépasser 100 mètres");
		}
		return longueur;
	}

	public void setLongueur(double longueur) {
		this.longueur = longueur;
	}

	public double getIntensite() {
		return intensite;
	}

	public void setIntensite(double intensite) {
		this.intensite = intensite;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}

	public double getResistance() {
		return resistance;
	}

	public void setResistance(double resistance) {
		this.resistance = resistance;
	}

	public double getTension() {
		return tension;
	}

	public void setTension(double tension) {
		this.tension = tension;
	}

	public double getPuissance() {
		return puissance;
	}

	public void setPuissance(double puissance) {
		this.puissance = puissance;
	}

	public double getPuissanceActive() {
		return puissanceActive;
	}

	public void setPuissanceActive(double puissanceActive) {
		this.puissanceActive = puissanceActive;
	}

	public double getPuissanceReactive() {
		return puissanceReactive;
	}

	public void setPuissanceReactive(double puissanceReactive) {
		this.puissanceReactive = puissanceReactive;
	}

	

	// Inner class with main method
	public static class Main {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
		}
	}
}
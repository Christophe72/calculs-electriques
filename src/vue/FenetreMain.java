package vue;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
import interfaces.Calculs;

public class FenetreMain extends JFrame  implements Calculs {

	private static final long serialVersionUID = 1L;
	
	// Champs de saisie pour les paramètres
	private JTextField txtCourant, txtTension, txtLongueur, txtResistivite;
	private JTextField txtPuissance, txtFacteurPuissance, txtTensionCalcul;
	
	// Zones d'affichage des résultats
	private JLabel lblResultatSection, lblResultatResistance, lblResultatPuissanceActive;
	private JLabel lblResultatPuissanceReactive, lblResultatTensionCalcul;
	
	// Zones d'affichage des formules
	private JLabel lblFormuleSection, lblFormuleResistance, lblFormulePuissanceActive;
	private JLabel lblFormulePuissanceReactive, lblFormuleTension;

	public FenetreMain() {
		initializeComponents();
		setupLayout();
		setupEventHandlers();
	}

	private void initializeComponents() {
		setTitle("Calculs Électriques");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(900, 700);
		
		// Initialisation des champs de saisie avec des exemples
		txtCourant = new JTextField("10", 10);
		txtCourant.setToolTipText("Exemple: 10 A (ampères) - Courant nominal du circuit");
		
		txtTension = new JTextField("2", 10);
		txtTension.setToolTipText("Exemple: 2 V - Chute de tension maximale acceptée (généralement 3% de la tension nominale)");
		
		txtLongueur = new JTextField("50", 10);
		txtLongueur.setToolTipText("Exemple: 50 m - Distance entre le tableau et l'équipement");
		
		txtResistivite = new JTextField("0.018", 10);
		txtResistivite.setToolTipText("Cuivre: 0.018 Ω·mm²/m | Aluminium: 0.028 Ω·mm²/m à 20°C");
		
		txtPuissance = new JTextField("2300", 10);
		txtPuissance.setToolTipText("Exemple: 2300 W - Puissance de l'équipement à alimenter");
		
		txtFacteurPuissance = new JTextField("0.85", 10);
		txtFacteurPuissance.setToolTipText("Exemple: 0.85 - Entre 0 et 1 (moteurs: 0.8-0.9, éclairage: 0.9-1.0)");
		
		txtTensionCalcul = new JTextField("230", 10);
		txtTensionCalcul.setToolTipText("Exemple: 230 V (monophasé) ou 400 V (triphasé) - Tension du réseau");
		
		// Initialisation des labels de résultats
		lblResultatSection = new JLabel("Résultat: ");
		lblResultatResistance = new JLabel("Résultat: ");
		lblResultatPuissanceActive = new JLabel("Résultat: ");
		lblResultatPuissanceReactive = new JLabel("Résultat: ");
		lblResultatTensionCalcul = new JLabel("Résultat: ");
		
		// Initialisation des formules
		lblFormuleSection = new JLabel("<html>Formule: S = (ρ × I × L) / ΔU<br>S: Section (mm²), ρ: Résistivité, I: Courant (A), L: Longueur (m), ΔU: Chute de tension (V)</html>");
		lblFormuleResistance = new JLabel("<html>Formule: R = (ρ × L) / S<br>R: Résistance (Ω), ρ: Résistivité, L: Longueur (m), S: Section (mm²)</html>");
		lblFormulePuissanceActive = new JLabel("<html>Formule: P = U × I × cos(φ)<br>P: Puissance active (W), U: Tension (V), I: Courant (A), cos(φ): Facteur de puissance</html>");
		lblFormulePuissanceReactive = new JLabel("<html>Formule: Q = U × I × sin(φ)<br>Q: Puissance réactive (VAR), U: Tension (V), I: Courant (A), sin(φ): sin(arccos(facteur de puissance))</html>");
		lblFormuleTension = new JLabel("<html>Formule: U = P / (I × cos(φ))<br>U: Tension (V), P: Puissance (W), I: Courant (A), cos(φ): Facteur de puissance</html>");
	}

	private void setupLayout() {
		setLayout(new BorderLayout());
		
		JPanel mainPanel = new JPanel(new GridLayout(5, 1, 5, 5));
		
		// Panel pour calcul de section
		JPanel sectionPanel = createCalculPanel("Calcul de Section", 
			new String[]{"Courant (A):", "Longueur (m):", "Résistivité (Ω·mm²/m):", "Chute tension max (V):"},
			new JTextField[]{txtCourant, txtLongueur, txtResistivite, txtTension},
			lblFormuleSection, lblResultatSection, "Calculer Section");
		
		// Panel pour calcul de résistance
		JPanel resistancePanel = createCalculPanel("Calcul de Résistance",
			new String[]{"Longueur (m):", "Résistivité (Ω·mm²/m):", "Section (mm²):"},
			new JTextField[]{txtLongueur, txtResistivite, new JTextField(10)},
			lblFormuleResistance, lblResultatResistance, "Calculer Résistance");
		
		// Panel pour puissance active
		JPanel puissanceActivePanel = createCalculPanel("Calcul Puissance Active",
			new String[]{"Tension (V):", "Courant (A):", "Facteur puissance:"},
			new JTextField[]{txtTensionCalcul, txtCourant, txtFacteurPuissance},
			lblFormulePuissanceActive, lblResultatPuissanceActive, "Calculer P. Active");
		
		// Panel pour puissance réactive
		JPanel puissanceReactivePanel = createCalculPanel("Calcul Puissance Réactive",
			new String[]{"Tension (V):", "Courant (A):", "Facteur puissance:"},
			new JTextField[]{txtTensionCalcul, txtCourant, txtFacteurPuissance},
			lblFormulePuissanceReactive, lblResultatPuissanceReactive, "Calculer P. Réactive");
		
		// Panel pour calcul de tension
		JPanel tensionPanel = createCalculPanel("Calcul de Tension",
			new String[]{"Puissance (W):", "Courant (A):", "Facteur puissance:"},
			new JTextField[]{txtPuissance, txtCourant, txtFacteurPuissance},
			lblFormuleTension, lblResultatTensionCalcul, "Calculer Tension");
		
		mainPanel.add(sectionPanel);
		mainPanel.add(resistancePanel);
		mainPanel.add(puissanceActivePanel);
		mainPanel.add(puissanceReactivePanel);
		mainPanel.add(tensionPanel);
		
		add(mainPanel, BorderLayout.CENTER);
	}

	private JPanel createCalculPanel(String title, String[] labels, JTextField[] fields, 
			JLabel formule, JLabel resultat, String buttonText) {
		JPanel panel = new JPanel(new BorderLayout());
		panel.setBorder(new TitledBorder(title));
		
		JPanel inputPanel = new JPanel(new GridLayout(labels.length, 2, 5, 5));
		for (int i = 0; i < labels.length; i++) {
			inputPanel.add(new JLabel(labels[i]));
			inputPanel.add(fields[i]);
		}
		
		JPanel formulPanel = new JPanel(new BorderLayout());
		formulPanel.add(formule, BorderLayout.NORTH);
		formulPanel.add(resultat, BorderLayout.CENTER);
		
		JButton button = new JButton(buttonText);
		setupButtonAction(button, buttonText);
		
		panel.add(inputPanel, BorderLayout.NORTH);
		panel.add(formulPanel, BorderLayout.CENTER);
		panel.add(button, BorderLayout.SOUTH);
		
		return panel;
	}

	private void setupButtonAction(JButton button, String action) {
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					switch (action) {
						case "Calculer Section":
							double section = calculerSection();
							lblResultatSection.setText("Section = " + String.format("%.2f", section) + " mm²");
							break;
						case "Calculer Résistance":
							double resistance = calculerResistance();
							lblResultatResistance.setText("Résistance = " + String.format("%.4f", resistance) + " Ω");
							break;
						case "Calculer P. Active":
							double pActive = calculerPuissanceActive();
							lblResultatPuissanceActive.setText("Puissance Active = " + String.format("%.2f", pActive) + " W");
							break;
						case "Calculer P. Réactive":
							double pReactive = calculerPuissanceReactive();
							lblResultatPuissanceReactive.setText("Puissance Réactive = " + String.format("%.2f", pReactive) + " VAR");
							break;
						case "Calculer Tension":
							double tension = calculerTension();
							lblResultatTensionCalcul.setText("Tension = " + String.format("%.2f", tension) + " V");
							break;
					}
				} catch (NumberFormatException ex) {
					javax.swing.JOptionPane.showMessageDialog(FenetreMain.this, 
						"Veuillez saisir des valeurs numériques valides!", "Erreur de saisie", 
						javax.swing.JOptionPane.ERROR_MESSAGE);
				}
			}
		});
	}

	private void setupEventHandlers() {
		// Les event handlers sont configurés dans setupButtonAction
	}

	public double calculerSection() {
		// Formule: S = (ρ × I × L) / ΔU
		double courant = Double.parseDouble(txtCourant.getText());
		double longueur = Double.parseDouble(txtLongueur.getText());
		double resistivite = Double.parseDouble(txtResistivite.getText());
		double chuteTemsion = Double.parseDouble(txtTension.getText());
		
		return (resistivite * courant * longueur) / chuteTemsion;
	}

	public double calculerResistance() {
		// Formule: R = (ρ × L) / S
		double longueur = Double.parseDouble(txtLongueur.getText());
		double resistivite = Double.parseDouble(txtResistivite.getText());
		double section = 2.5; // Section par défaut, vous pouvez ajouter un champ pour cela
		
		return (resistivite * longueur) / section;
	}

	public double calculerPuissanceActive() {
		// Formule: P = U × I × cos(φ)
		double tension = Double.parseDouble(txtTensionCalcul.getText());
		double courant = Double.parseDouble(txtCourant.getText());
		double facteurPuissance = Double.parseDouble(txtFacteurPuissance.getText());
		
		return tension * courant * facteurPuissance;
	}

	public double calculerPuissanceReactive() {
		// Formule: Q = U × I × sin(φ)
		double tension = Double.parseDouble(txtTensionCalcul.getText());
		double courant = Double.parseDouble(txtCourant.getText());
		double facteurPuissance = Double.parseDouble(txtFacteurPuissance.getText());
		double sinPhi = Math.sqrt(1 - Math.pow(facteurPuissance, 2));
		
		return tension * courant * sinPhi;
	}

	public double calculerTension() {
		// Formule: U = P / (I × cos(φ))
		double puissance = Double.parseDouble(txtPuissance.getText());
		double courant = Double.parseDouble(txtCourant.getText());
		double facteurPuissance = Double.parseDouble(txtFacteurPuissance.getText());
		
		return puissance / (courant * facteurPuissance);
	}

	public static void main(String[] args) {
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				new FenetreMain().setVisible(true);
			}
		});
	}
}
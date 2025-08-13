/**
 * 
 */
package interfaces;

/**
 * 
 */
public interface Calculs {

	/**
	 * Effectue le calcul de la section du conducteur.
	 * 
	 * @return la section du conducteur en mm²
	 */
	double calculerSection( );

	/**
	 * Effectue le calcul de la résistance du conducteur.
	 * 
	 * @return la résistance du conducteur en ohms
	 */
	double calculerResistance();

	/**
	 * Effectue le calcul de la puissance active.
	 * 
	 * @return la puissance active en watts
	 */
	double calculerPuissanceActive();

	/**
	 * Effectue le calcul de la puissance réactive.
	 * 
	 * @return la puissance réactive en volt-ampères réactifs (VAR)
	 */
	double calculerPuissanceReactive();

	/**
	 * Effectue le calcul de la tension.
	 * 
	 * @return la tension en volts
	 */
	double calculerTension();
}

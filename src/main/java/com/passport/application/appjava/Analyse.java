package com.passport.application.appjava;

import com.guilloches.application.Detection;
import com.guilloches.application.FranceDrivingLicence;
import com.guilloches.application.FranceIdentityDetection;
import com.guilloches.application.FranceTitreSejour;

import Interface.PrintImage;

import org.opencv.core.Mat;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe Analyse
 * 
 * @author
 *
 */
public class Analyse implements ActionListener {
	private final JFrame window;

	private String path = "";

	/**
	 * Constructeur Analyse avec la fenêtre
	 * 
	 * @param window : fenêtre à passer en paramètre
	 */
	public Analyse(JFrame window) {
		this.window = window;

	}

	/**
	 * Action lancée lorsque l'on appuye sur un bouton du menu
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		try {
			Object e = evt.getSource();
			JMenuItem event = (JMenuItem) e;
			switch (event.getName()) {
			// analyse avec masque
			case "MASK":
				buttonActionPerformed(AnalyseType.MASK);
				break;
			// analyse avec guilloches
			case "GUILLOCHE":
				buttonActionPerformed(AnalyseType.GUILLOCHE);
				break;
			default:
				break;
			}
		} catch (IOException ex) {
			Logger.getLogger(PrintImage.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	/**
	 * Lancement de l'analyse
	 * 
	 * @param type : type d'analyse a effectuer
	 * @throws IOException : exception générée
	 */
	public void buttonActionPerformed(AnalyseType type) throws IOException {
		// Vérification s'il y a déjà un élément sur la fenêtre
		if (window.getContentPane().getComponentCount() > 0) {
			JLabel source = (JLabel) window.getContentPane().getComponent(0);
			JLabel save = PrintImage.getFrame();
			// ensuite on lance la bonne analyse
			if (type.equals(AnalyseType.GUILLOCHE)) {

				// Possibilités pour les guilloches
				Object[] possibilities = { "Carte d'identité", "Permis de conduire", "Titre de séjour", "Autres" };
				// Affichage pour le choix du document à analyser
				String typeAnalyse = (String) JOptionPane.showInputDialog(window,
						"Sélectionnez le type de carte pour analyse des guilloches :", "Sélection du type de carte",
						JOptionPane.PLAIN_MESSAGE, null, possibilities, "Carte d'identité");
				Detection detectionGuilloches = null;
				switch (typeAnalyse) {
				// carte identité
				case "Carte d'identité":
					detectionGuilloches = new FranceIdentityDetection(new File(path));
					break;
				// Permis de conduire
				case "Permis de conduire":
					detectionGuilloches = new FranceDrivingLicence(new File(path));
					break;
				// titre de séjour
				case "Titre de séjour":
					detectionGuilloches = new FranceTitreSejour(new File(path));
					break;
				default:
					JOptionPane.showMessageDialog(null, "Type de carte non pris en charge pour analyse des guilloches",
							"Erreur", JOptionPane.ERROR_MESSAGE);
					break;
				}
				detectionGuilloches.execution();
				Mat resultImage = detectionGuilloches.getMat();
				source = Tool.getJLabel(source, resultImage);

			} else if (type.equals(AnalyseType.MASK)) {

				JLabel mask = new JLabel();
				// Possibilité pour les masques
				Object[] possibilities = { "Carte d'identité Neerlandaise", "Titre de sejour", "Autres" };
				// Affichage pour le choix du masque
				String typeAnalyse = (String) JOptionPane.showInputDialog(window, "Sélectionnez le type de carte:",
						"Sélection du type de carte", JOptionPane.PLAIN_MESSAGE, null, possibilities,
						"Carte d'identité");
				// Vérifier si nous avons bien choisi
				if (typeAnalyse != null) {
					switch (typeAnalyse) {
					// CHoix d'un titre de séjour
					case "Titre de sejour":
						// Choisir le bon type de masque à appliquer
						Object[] twoPossiblities = { "Scanné avec imprimante", "Scanné avec téléphone" };
						String typeAnalysetitre = (String) JOptionPane.showInputDialog(window,
								"Sélectionnez le type de titre de séjour :", "Sélection du type de titre de séjour",
								JOptionPane.PLAIN_MESSAGE, null, twoPossiblities, " Titre de séjour");
						// Vérifier qu'un masque a bien été choisi
						if (typeAnalysetitre != null) {
							mask = Mask.run(save, typeAnalysetitre);
						}
						break;
					// Carte d'identité néerlandaise
					case "Carte d'identité Neerlandaise":
						mask = Mask.run(save, typeAnalyse);
						break;
					default:
						JOptionPane.showMessageDialog(null,
								"Type de carte non pris en charge pour appliquer un masque ", "Erreur",
								JOptionPane.ERROR_MESSAGE);
						break;
					}
					// MAJ affichage
					window.remove(window.getContentPane().getComponent(0));
					window.add(mask);
				}
			} else {
				JOptionPane.showMessageDialog(null, "Type de carte non pris en charge pour analyse des guilloches",
						"Erreur", JOptionPane.ERROR_MESSAGE);
			}
			window.repaint();
			window.revalidate();
			window.setVisible(true);
		} else {
			JOptionPane.showMessageDialog(null, "Message d'erreur : aucun fichier choisi", "Erreur",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Fonction de véréfication de l'égalité de 2 analyses
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Analyse other = (Analyse) obj;
		if (path == null) {
			if (other.path != null)
				return false;
		} else if (!path.equals(other.path))
			return false;
		if (window == null) {
			if (other.window != null)
				return false;
		} else if (!window.equals(other.window))
			return false;
		return true;
	}

	/**
	 * Mettre à jour le path
	 *
	 * @param path : nouveau path
	 */
	public void setPath(String path) {
		this.path = path;
	}

	/**
	 * Getter de la fenêtre
	 *
	 * @return la fenêtre
	 */
	public JFrame getWindow() {
		return window;
	}

	/**
	 * Getter du path
	 *
	 * @return le chemin
	 */
	public String getPath() {
		return path;
	}

}

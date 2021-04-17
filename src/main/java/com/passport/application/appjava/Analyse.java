package com.passport.application.appjava;

import com.guilloches.application.FranceIdentityDetection;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe d'analyse qui va lancer la bonne analyse
 * 
 * @author
 *
 */
public class Analyse implements ActionListener {

	private final JFrame window;
	private String path = "";

	/**
	 * Constructeur d'analyse
	 * 
	 * @param window : fenêtre d'affichage
	 */
	public Analyse(JFrame window) {
		this.window = window;
	}

	/**
	 * Choix du type d'analyse à lancer
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		System.out.println(evt);
		try {
			Object e = evt.getSource();
			JMenuItem event = (JMenuItem) e;
			switch (event.getName()) {
			// Analyse complète
			case "COMPLETE":
				buttonActionPerformed(AnalyseType.COMPLETE);
				break;
			// Analyse avec masque
			case "MASK":
				buttonActionPerformed(AnalyseType.MASK);
				break;
			// Analyse avec guilloche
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
	 * Lancement de la bonne analyse en fonction du bouton sur lequel on appuye
	 * 
	 * @param type : type d'analyse
	 * @throws IOException : exception générée
	 */
	public void buttonActionPerformed(AnalyseType type) throws IOException {

		JLabel jlabel = null;
		// Vérification s'il y a déjà un élément sur la fenêtre
		if (window.getContentPane().getComponentCount() > 0) {
			// si oui on le supprime
			JLabel source = (JLabel) window.getContentPane().getComponent(0);
			window.remove(window.getContentPane().getComponent(0));
			try {
				// ensuite on lance la bonne analyse
				if (type.equals(AnalyseType.COMPLETE)) {
					System.out.println("Comp");
					//////// TODOOOOOOOOO//////////

				} else if (type.equals(AnalyseType.GUILLOCHE)) {
					FranceIdentityDetection fid1 = new FranceIdentityDetection(new File(path));
					fid1.execution();
				} else if (type.equals(AnalyseType.MASK)) {

					Object[] possibilities = {"Carte d'identité Neerlandaise", "Titre de sejour", "Autres"};
					String typeAnalyse = (String) JOptionPane.showInputDialog(window,
							"Sélectionnez le type de carte:", "Sélection du type de carte",
							JOptionPane.PLAIN_MESSAGE, null, possibilities, "Carte d'identité");
					switch (typeAnalyse) {
						case "Titre de sejour":
							Object[] twoPossiblities = {"Scanné avec imprimante", "Scanné avec téléphone "};
							String typeAnalysetitre = (String) JOptionPane.showInputDialog(window,
									"Sélectionnez le type de titre de séjour :", "Sélection du type de titre de séjour",
									JOptionPane.PLAIN_MESSAGE, null, twoPossiblities, " Titre de séjour");
							jlabel = Mask.run(source, typeAnalysetitre);
							break;
						case "Carte d'identité Neerlandaise":
							jlabel = Mask.run(source, typeAnalyse);
							break;
						default:
							JOptionPane.showMessageDialog(null,
									"Type de carte non pris en charge pour appliquer un masque ", "Erreur",
									JOptionPane.ERROR_MESSAGE);
							break;
					}
					if (jlabel != null) {
						window.add(jlabel);
						// On met à jour la fenêtre
						window.repaint();
						window.revalidate();
						window.setVisible(true);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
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

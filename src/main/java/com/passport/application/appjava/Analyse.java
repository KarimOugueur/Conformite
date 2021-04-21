package com.passport.application.appjava;

import javax.swing.*;

import org.opencv.core.Mat;

import com.guilloches.application.Detection;
import com.guilloches.application.FranceDrivingLicence;
import com.guilloches.application.FranceIdentityDetection;
import com.guilloches.application.FranceTitreSejour;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Analyse implements ActionListener {
	private final JFrame window;

	private String path = "";

	public Analyse(JFrame window) {
		this.window = window;

	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		try {
			Object e = evt.getSource();
			JMenuItem event = (JMenuItem) e;
			switch (event.getName()) {
			case "COMPLETE":
				buttonActionPerformed(AnalyseType.COMPLETE);
				break;
			case "MASK":
				buttonActionPerformed(AnalyseType.MASK);
				break;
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

	void buttonActionPerformed(AnalyseType type) throws IOException {
		if (window.getContentPane().getComponentCount() > 0) {
			JLabel source = (JLabel) window.getContentPane().getComponent(0);
			// window.remove(window.getContentPane().getComponent(0));
			try {
				if (type.equals(AnalyseType.COMPLETE)) {
					System.out.println("Comp");

				} else if (type.equals(AnalyseType.GUILLOCHE)) {
					Object[] possibilities = { "Carte d'identité", "Permis de conduire", "Titre de séjour", "Autres" };
					String typeAnalyse = (String) JOptionPane.showInputDialog(window,
							"Sélectionnez le type de carte pour analyse des guilloches :", "Sélection du type de carte",
							JOptionPane.PLAIN_MESSAGE, null, possibilities, "Carte d'identité");
					Detection detectionGuilloches = null;
					switch (typeAnalyse) {
					case "Carte d'identité":
						detectionGuilloches = new FranceIdentityDetection(new File(path));
						break;
					case "Permis de conduire":
						detectionGuilloches = new FranceDrivingLicence(new File(path));
						break;
					case "Titre de séjour":
						detectionGuilloches = new FranceTitreSejour(new File(path));
						break;
					default:
						JOptionPane.showMessageDialog(null,
								"Type de carte non pris en charge pour analyse des guilloches", "Erreur",
								JOptionPane.ERROR_MESSAGE);
						break;
					}
					detectionGuilloches.execution();
					Mat resultImage = detectionGuilloches.getMat();
					source = Tool.getJLabel(source, resultImage);
				} else if (type.equals(AnalyseType.MASK)) {
					System.out.println("Mask");
					window.add(Mask.run(source));
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			window.repaint();
			window.revalidate();
			window.setVisible(true);
		} else {
			JOptionPane.showMessageDialog(null, "Message d'erreur : aucun fichier choisi", "Erreur",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void setPath(String path) {
		this.path = path;
	}
}

package com.passport.application.appjava;

import static java.awt.event.KeyEvent.VK_ENTER;

import java.io.File;

import org.assertj.swing.edt.FailOnThreadViolationRepaintManager;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.finder.JOptionPaneFinder;
import org.assertj.swing.fixture.FrameFixture;
import org.assertj.swing.fixture.JOptionPaneFixture;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Interface.Window;

public class TestTitreSejour {
	private Window frame;
	private FrameFixture window;
	private File file;

	/**
	 * Fonction déclenchée avant toutes les autres
	 */
	@BeforeClass
	public static void setUpOnce() {
		FailOnThreadViolationRepaintManager.install();
	}

	@Before
	public void setUp() {
		frame = GuiActionRunner.execute(Window::new);
		window = new FrameFixture(frame);
		file = new File("document/titreSejour/ok.jpeg");
	}

	/**
	 * Nous ne pouvons pas lancer plusieurs tests à la suite, nous avons créé un
	 * scénario test pour tous ceux prévus
	 */
	@Test
	public void tests() {
		// Test réussi pas d'erreur
		lancerAnalyse(file);

		// Problème d'alignement prénom date de naissance
		file = new File("document/titreSejour/alignement1_3.jpg");
		lancerAnalyse(file);

		// Problème d'alignement naionalité
		file = new File("document/titreSejour/alignement2_nat.jpg");
		lancerAnalyse(file);

		// Problème d'alignement nom et prénom
		file = new File("document/titreSejour/alignement3_2.jpg");
		lancerAnalyse(file);

		// Problème décalages sur 5 champs : nom, prénom, sexe, type carte, numéro
		file = new File("document/titreSejour/décalage2_5.jpg");
		lancerAnalyse(file);

		// Problème décalage total
		file = new File("document/titreSejour/décalage3_total.jpg");
		lancerAnalyse(file);

		// Problème décalage (nom, numéro) et alignement (nationalite, sexe)
		file = new File("document/titreSejour/aligne2décale2.jpg");
		lancerAnalyse(file);
	}

	/**
	 * Méthode pour lancer l'analyse
	 * 
	 * @param file : fichier à analyser
	 */
	private void lancerAnalyse(File file) {
		window.menuItem("Open").click();
		window.fileChooser("OpenChooser").setCurrentDirectory(file);
		window.fileChooser("OpenChooser").selectFile(file);
		window.fileChooser("OpenChooser").approve();
		window.menuItem(AnalyseType.MASK.toString()).click();
		window.dialog().optionPane().comboBox().click().selectItem(1);
		window.dialog().optionPane().buttonWithText("OK").click();
		window.dialog().click();
		window.dialog().click();
		JOptionPaneFixture frameBis = JOptionPaneFinder.findOptionPane().using(window.robot());
		frameBis.pressKey(VK_ENTER);
	}
}

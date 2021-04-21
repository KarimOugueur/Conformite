package com.passport.application.appjava;

import org.assertj.swing.edt.FailOnThreadViolationRepaintManager;
import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.finder.JOptionPaneFinder;
import org.assertj.swing.fixture.FrameFixture;
import static java.awt.event.KeyEvent.*;
import java.io.File;

import org.assertj.swing.fixture.JOptionPaneFixture;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import Interface.Window;

/**
 * Test class for Dutch Card
 * 
 * @author
 *
 */
public class TestDutchCard {
	private Window frame;
	private FrameFixture window;
	private File file;

	/**
	 * 
	 */
	@BeforeClass
	public static void setUpOnce() {
		FailOnThreadViolationRepaintManager.install();
	}

	@Before
	public void setUp() {
		frame = GuiActionRunner.execute(Window::new);
		window = new FrameFixture(frame);
		file = new File("document/image/dutch_card.jpg");
	}

	/**
	 * Nous ne pouvons pas lancer plusieurs tests à la suite, nous avons créé un
	 * scénario test pour tous ceux prévus
	 */
	@Test
	public void tests() {
		// Test réussi pas d'erreur
		lancerAnalyse(file);

		// Problème d'alignement nationalité et nom de famille
		file = new File("document/image/Alignement.jpg");
		lancerAnalyse(file);

		// Problème d'alignement date d'expiration et délivrance, numéro de carte
		file = new File("document/image/alignement2.jpg");
		lancerAnalyse(file);

		// Problème d'alignement nom et sexe
		file = new File("document/image/alignement3.jpg");
		lancerAnalyse(file);

		// Problème nationalité et nom de famille
		file = new File("document/image/Decalage.jpg");
		lancerAnalyse(file);

		// Problème décalage date de délivrance
		file = new File("document/image/decalage2.jpg");
		lancerAnalyse(file);

		// Problème décalage date de délivrance et d'expiration
		file = new File("document/image/decalage3.jpg");
		lancerAnalyse(file);

		// Problème décalage date d'expiration et délivrance, date d'anniversaire,
		// numéro
		file = new File("document/image/decalage4.jpg");
		lancerAnalyse(file);

		// Problème décalage de tous les champs sauf le
		// numéro, le numéro est considéré comme décalé car tout est comparé au premier
		// champ
		file = new File("document/image/decalage5.jpg");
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
		window.fileChooser().selectFile(new File("Mask/Carte_ID_Neerlandaise.json"));
		window.fileChooser().approve();
		JOptionPaneFixture frameBis = JOptionPaneFinder.findOptionPane().using(window.robot());
		frameBis.pressKey(VK_ENTER);
	}
}

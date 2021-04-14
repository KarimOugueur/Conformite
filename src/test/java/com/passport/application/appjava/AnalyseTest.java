package com.passport.application.appjava;

import static java.awt.event.KeyEvent.VK_ENTER;

import java.io.File;

import org.assertj.swing.edt.GuiActionRunner;
import org.assertj.swing.finder.JOptionPaneFinder;
import org.assertj.swing.fixture.FrameFixture;
import org.assertj.swing.fixture.JOptionPaneFixture;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Test unitaire classe Analyse
 * 
 * @author JOUVIN
 *
 */
public class AnalyseTest {

	private Window frame;
	private FrameFixture window;

	@Before
	public void setUp() {
		frame = GuiActionRunner.execute(Window::new);
		window = new FrameFixture(frame);
	}

	/**
	 * Test constructeur, setter et getters
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void tests() {
//		Analyse analyse = new Analyse(frame);
//		Assert.assertEquals(analyse.getPath(), "");
//		Assert.assertEquals(analyse.getWindow(), frame);
//		analyse.setPath("test");
//		Assert.assertEquals(analyse.getPath(), "test");
	}
	
	/**
	 * Test equals
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testEquals() {
		Analyse analyse = new Analyse(frame);
		Assert.assertTrue(analyse.equals(analyse));
		Assert.assertFalse(analyse.equals(new Analyse(null)));
	}
	
	/**
	 * Test d'analyse masque
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testAnalyseMasque() {
		File file = new File("document/image/dutch_card.jpg");
        window.menuItem("Open").click();
        window.fileChooser("OpenChooser").setCurrentDirectory(file);
        window.fileChooser("OpenChooser").selectFile(file);
        window.fileChooser("OpenChooser").approve();
        window.menuItem(AnalyseType.MASK
        		.toString()).click();
        window.fileChooser().selectFile(new File("Mask/Carte_ID_Neerlandaise.json"));
        window.fileChooser().approve();
        JOptionPaneFixture frame = JOptionPaneFinder.findOptionPane().using(window.robot());
        frame.pressKey(VK_ENTER);
	}
	
	/**
	 * Test d'analyse complète
	 * 
	 * @author JOUVIN
	 */
//	@Test
//	public void testAnalyseComplete() {
//		File file = new File("document/image/dutch_card.jpg");
//        window.menuItem("Open").click();
//        window.fileChooser("OpenChooser").setCurrentDirectory(file);
//        window.fileChooser("OpenChooser").selectFile(file);
//        window.fileChooser("OpenChooser").approve();
//        window.menuItem(AnalyseType.MASK
//        		.toString()).click();
//        window.fileChooser().selectFile(new File("Mask/Carte_ID_Neerlandaise.json"));
//        window.fileChooser().approve();
//        JOptionPaneFixture frame = JOptionPaneFinder.findOptionPane().using(window.robot());
//        frame.pressKey(VK_ENTER);
//        window.menuItem("Close").click();
//	}

	/**
	 * Test d'analyse Guilloches
	 * 
	 * @author JOUVIN
	 */
	//@Test
//	public void testAnalyseGuilloches() {
//		File file = new File("document/image/dutch_card.jpg");
//        window.menuItem("Open").click();
//        window.fileChooser("OpenChooser").setCurrentDirectory(file);
//        window.fileChooser("OpenChooser").selectFile(file);
//        window.fileChooser("OpenChooser").approve();
//        window.menuItem(AnalyseType.MASK
//        		.toString()).click();
//        window.fileChooser().selectFile(new File("Mask/Carte_ID_Neerlandaise.json"));
//        window.fileChooser().approve();
//        JOptionPaneFixture frame = JOptionPaneFinder.findOptionPane().using(window.robot());
//        frame.pressKey(VK_ENTER);
//        window.menuItem("Close").click();
//	}
	
	@Test
	public void testGetWindow() {
		Analyse an = new Analyse(frame);
		Assert.assertEquals(an.getWindow(), frame);
	}
}

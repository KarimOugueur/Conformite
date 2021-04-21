package com.passport.application.appjava;

import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import Interface.Window;
import Interface.WindowManager;

/**
 * Classe de tests unitaires Window
 * @author JOUVIN
 *
 */
public class WindowTest {
	
	private Window w;

	@Before
	public void setUp() {
		w = new Window();
	}

	/**
	 * Test du constructeur Window
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor() {
		Assert.assertEquals(w.getTitle(), "Main window");
		Assert.assertEquals(w.getExtendedState(), JFrame.MAXIMIZED_BOTH);
		Assert.assertEquals(w.getDefaultCloseOperation(), JFrame.EXIT_ON_CLOSE);
		Assert.assertTrue(w.isVisible());
	}
	
	/**
	 * Test du menu
	 * 
	 * @author JOUVINs
	 */
	@Test 
	public void testInitialisationMenu() {

		nu.pattern.OpenCV.loadLocally();
		JMenuBar menuBar;
		JMenu menu;
		JMenuItem menuItem;

		// Creation de la windowManager
		WindowManager WindowM = new WindowManager(w);
		
		// Creation de la bar de menu
		menuBar = new JMenuBar();

		// Premier JMenu choisir un document ou fermer la fenêtre
		menu = new JMenu("File");
		menu.setMnemonic(KeyEvent.VK_A);
		menu.getAccessibleContext().setAccessibleDescription("Control the window");
		menuBar.add(menu);

		// Option de choix de document
		menuItem = new JMenuItem("Open", KeyEvent.VK_A);
		menuItem.setName("Open");
		menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.ALT_DOWN_MASK));
		menuItem.getAccessibleContext().setAccessibleDescription("Allow you to select and open a file");
		menuItem.addActionListener(WindowM);
		menu.add(menuItem);

		// Option pour fermer la fenêtre
		menuItem = new JMenuItem("Close", KeyEvent.VK_T);
		menuItem.setName("Close");
		menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_1, InputEvent.ALT_DOWN_MASK));
		menuItem.getAccessibleContext().setAccessibleDescription("Allow you to close the window");
		menuItem.addActionListener(WindowM);
		menu.add(menuItem);

		// Second JMenu pour choisir l'analyse
		menu = new JMenu("Edition");
		menu.setMnemonic(KeyEvent.VK_N);
		menu.getAccessibleContext().setAccessibleDescription("Control the content");
		menuBar.add(menu);

		// Choix d'analyse complète
		menuItem = new JMenuItem("Analyse complète", KeyEvent.VK_T);
		menuItem.setName(AnalyseType.COMPLETE.toString());
		menuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_3, InputEvent.ALT_DOWN_MASK));
		menuItem.getAccessibleContext().setAccessibleDescription("Démarre une analyse complète");
		menuItem.addActionListener(WindowM);
		menu.add(menuItem);

		// Choix d'analyse avec masque
		menuItem = new JMenuItem("Analyse avec masque", KeyEvent.VK_T);
		menuItem.setName(AnalyseType.MASK.toString());
		menuItem.getAccessibleContext().setAccessibleDescription("Démarre une analyse de type masque");
		menuItem.addActionListener(WindowM);
		menu.add(menuItem);

		// Choix d'analyse avec Guilloches
		menuItem = new JMenuItem("Analyse des guilloches", KeyEvent.VK_T);
		menuItem.setName(AnalyseType.GUILLOCHE.toString());
		menuItem.getAccessibleContext().setAccessibleDescription("Démarre une analyse de type guilloche");
		menuItem.addActionListener(WindowM);
		menu.add(menuItem);
	
		Window w2 = new Window();
		w2.menu();
		
		// Vérification du menu
		Assert.assertEquals(w.getMenuBar(), w2.getMenuBar());
	}
}

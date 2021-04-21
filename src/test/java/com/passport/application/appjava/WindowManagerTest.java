package com.passport.application.appjava;

import java.util.ArrayList;
import java.util.List;
import org.junit.Assert;
import org.junit.Test;

import Interface.FileTypeFilter;
import Interface.Window;
import Interface.WindowManager;

/**
 * Classe de tests unitaires WindowManager
 * 
 * @author JOUVIN
 *
 */
public class WindowManagerTest {

	private WindowManager wm;

	/**
	 * Test du constructeur Window
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor1() {
		wm = new WindowManager();
		Assert.assertEquals(wm.getFileChooser().getName(), "OpenChooser");
		Assert.assertEquals(wm.getAn(), null);
	}

	/**
	 * Test du constructeur Window avec un paramètre JFrame
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor2() {
		wm = new WindowManager(new Window());
		Assert.assertEquals(wm.getFileChooser().getName(), "OpenChooser");
		// Vérifier si la liste des filtres a bien été initialisée
		FileTypeFilter filterPng = new FileTypeFilter(".png", "png File");
		FileTypeFilter filterJpeg = new FileTypeFilter(".jpeg", "jpeg File");
		FileTypeFilter filterJpg = new FileTypeFilter(".jpg", "jpg File");
		List<String> fileTypeFilterList = new ArrayList<String>();
		fileTypeFilterList.add(filterJpeg.getExtension());
		fileTypeFilterList.add(filterPng.getExtension());
		fileTypeFilterList.add(filterJpg.getExtension());
		Assert.assertEquals(wm.getFileTypeFilterList(), fileTypeFilterList);
	}

	/**
	 * Test de vérification d'ajout de filtres
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testAddFilter() {
		wm = new WindowManager();
		FileTypeFilter f = new FileTypeFilter(".png", "png File");
		wm.addFilter(f);
		// Vérification si le filtre a bien été ajouté
		Assert.assertEquals(wm.getFileTypeFilterList().size(), 1);
		Assert.assertEquals(wm.getFileTypeFilterList().get(0), f.getExtension());
	}

	/**
	 * Test Getter d'analyse
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testGetAnalyse() {
		wm = new WindowManager();
		Assert.assertEquals(wm.getAn(), null);
		Window w = new Window();
		wm = new WindowManager(w);
		Assert.assertEquals(wm.getAn(), new Analyse(w));
	}

	/**
	 * Test Getter Window
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testGetWindow() {
		Window w = new Window();
		wm = new WindowManager(w);
		Assert.assertEquals(wm.getWindow(), w);
	}

	/**
	 * Test Getter liste de filtres
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testGetListeFiltres() {
		wm = new WindowManager();
		FileTypeFilter filterPng = new FileTypeFilter(".png", "png File");
		FileTypeFilter filterJpeg = new FileTypeFilter(".jpeg", "jpeg File");
		FileTypeFilter filterJpg = new FileTypeFilter(".jpg", "jpg File");
		List<String> fileTypeFilterList = new ArrayList<String>();
		fileTypeFilterList.add(filterJpeg.getExtension());
		fileTypeFilterList.add(filterPng.getExtension());
		fileTypeFilterList.add(filterJpg.getExtension());
		Assert.assertEquals(wm.getFileTypeFilterList(), new ArrayList<String>());
		wm = new WindowManager(new Window());
		Assert.assertEquals(wm.getFileTypeFilterList(), fileTypeFilterList);
	}

	/**
	 * Test Ouverture du document (en l'occurence ouvrir le document dutch_card)
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testOpenDocument() {
		wm = new WindowManager(new Window());
		String doc = "document/image/dutch_card.jpg";
		// Choisir le document dutch_card
		Assert.assertEquals(wm.openDocument(doc), 
				wm.getFileChooser().getSelectedFile().getAbsolutePath());
		
		// test de retrievePath en même temps
		Assert.assertEquals(wm.retrivesPath(), 
				wm.getFileChooser().getSelectedFile().getAbsolutePath());
	}
	
	/**
	 * Test Ouverture du document (un document non autorisé)
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testOpenDocumentNonAutorise() {
		wm = new WindowManager(new Window());
		String doc = "document/image_CNI/CNI(1).pdf";
		// Choisir le document dutch_card
		Assert.assertEquals(wm.openDocument(doc), 
				"");
	}
	
	/**
	 * Test fermeture de la fenêtre
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testCloseWindow() {
		wm = new WindowManager(new Window());
		wm.closeWindow();
		Assert.assertFalse(wm.getWindow().isVisible());
	}
	
	/**
	 * Test affichage d'un document
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testDisplayDoc() {
		wm = new WindowManager(new Window());
		wm.displayImage("document/image/Alignement.jpg");
		Assert.assertTrue(wm.getWindow().isVisible());
		Assert.assertEquals(wm.getWindow().getComponentCount(),1);
		wm.closeWindow();
	}
	
	/**
	 * Test affichage d'un document quand il ya déjà un document présent
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testDisplayDoc2() {
		wm = new WindowManager(new Window());
		wm.displayImage("document/image/Alignement.jpg");
		wm.displayImage("document/image/alignement2.jpg");
		Assert.assertTrue(wm.getWindow().isVisible());
		Assert.assertEquals(wm.getWindow().getComponentCount(),1);
		wm.closeWindow();
	}

}

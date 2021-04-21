package com.passport.application.appjava;

import java.io.File;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import Interface.FileTypeFilter;

/**
 * Classe de tests unitaires FileTypeFilter
 * @author JOUVIN
 *
 */
public class FileTypeFilterTest {
	private FileTypeFilter ftf;

	/**
	 * Initialisation du FileTypeFilter
	 */
	@Before
	public void setUp() {
		ftf = new FileTypeFilter(".jpg", "jpeg document accepted");
	}

	/**
	 * Vérification de l'initialisation des attributs
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor() {
		Assert.assertEquals(ftf.getDescription(), "jpeg document accepted (*.jpg)");
		Assert.assertEquals(ftf.getExtension(),".jpg");
	}

	/**
	 * Vérification du getter Description
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testGetDescription() {
		Assert.assertEquals(ftf.getDescription(), "jpeg document accepted (*.jpg)");
	}
	
	/**
	 * Vérification du getter Extension
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testGetExtension() {
		Assert.assertEquals(ftf.getDescription(), "jpeg document accepted (*.jpg)");
	}
	
	/**
	 * Vérification de accept
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testAccept() {
		Assert.assertEquals(ftf.accept(new File("document/image/Alignement.jpg")), true);
	}
	
	/**
	 * Vérification de accept avec une mauvaise extension
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testAccept2() {
		Assert.assertEquals(ftf.accept(new File("document/image/Alignement.jp")), false);
	}
	
	/**
	 * Vérification de accept sans extension
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testAccept3() {
		Assert.assertEquals(ftf.accept(new File("document/image/Alignement")), false);
	}
}

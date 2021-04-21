package com.passport.application.appjava;

import java.awt.image.BufferedImage;

import org.junit.Assert;
import org.junit.Test;

/**
 * Classe de tests unitaires Buffobj
 * 
 * @author JOUVIN
 *
 */
public class BuffObjTest {
	private Buffobj bo;
	private BufferedImage bi;

	/**
	 * Premier test du constructeur avec la bufferedImage et l'angle
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor1() {
		bi = new BufferedImage(5, 5, 5);
		double angle = 5.0;
		bo = new Buffobj(bi, angle);
		Assert.assertEquals(bo.getBufferedImage(), bi);
		Assert.assertEquals(bo.getAngle(), angle, 0.0001);
	}

	/**
	 * Second test du constructeur avec la bufferedImage et la taille du pixel
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor2() {
		int px = 500;
		bo = new Buffobj(bi, px);
		Assert.assertEquals(bo.getBufferedImage(), bi);
		Assert.assertEquals(bo.getX(), px);
	}

	/**
	 * Troisième test du constructeur avec la bufferedImage
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testConstructor3() {
		bo = new Buffobj(bi);
		Assert.assertEquals(bo.getBufferedImage(), bi);
	}

	/**
	 * Premier test du constructeur avec la bufferedImage
	 * 
	 * @author JOUVIN
	 */
	@Test
	public void testToString() {
		int px = 500;
		bi = new BufferedImage(5, 5, 5);
		bo = new Buffobj(bi, px);
		String resultat = "Buffobj [bi=" + bi.toString() + ", angle=" + bo.getAngle() + ", x=" + bo.getX() + "]";
		Assert.assertEquals(bo.toString(), resultat);
	}
}

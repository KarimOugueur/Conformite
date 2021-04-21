package com.passport.application.appjava;

import java.awt.image.BufferedImage;

/**
 * Classe Buffobj pour chaque champ du masque
 * 
 * @author 
 *
 */
public class Buffobj {
	private BufferedImage bi;
	private double angle;
	private int x;

	/**
	 * Constructeur de classe avec l'image
	 * @param pbi : image associée
	 */
	public Buffobj(BufferedImage pbi) {
		bi = pbi;
	}

	/**
	 * Constructeur de classe avec l'image et le premier pixel
	 * @param pbi : image associée
	 * @param px : coordonnée x du premier pixel noir dans le champ
	 */
	public Buffobj(BufferedImage pbi, int px) {
		bi = pbi;
		x = px;
	}

	/**
	 * Constructeur de classe avec l'image et l'angle
	 * @param pbi
	 * @param pangle
	 */
	public Buffobj(BufferedImage pbi, double pangle) {
		bi = pbi;
		angle = pangle;
	}

	/**
	 * Getter de l'image
	 * @return l'image associée
	 */
	public BufferedImage getBufferedImage() {
		return bi;
	}

	/**
	 * Getter de l'angle
	 * @return l'angle
	 */
	public double getAngle() {
		return angle;
	}

	/**
	 * Getter de la position x du premier pixel noir
	 * @return la coordonnée x du premier pixel noir du champ 
	 */
	public int getX() {
		return x;
	}

	/**
	 * toString de la classe
	 */
	@Override
	public String toString() {
		return "Buffobj [bi=" + bi.toString() + ", angle=" + angle + ", x=" + x + "]";
	}

}
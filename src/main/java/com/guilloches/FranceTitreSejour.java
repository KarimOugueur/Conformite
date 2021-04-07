package com.guilloches.application;

import java.awt.Color;
import java.io.File;
import java.util.ArrayList;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfRect;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

import com.utilities.ScanManager;

public class FranceTitreSejour extends Detection {
	public FranceTitreSejour() {
		super();
	}

	public FranceTitreSejour(File file) {
		super(file);
	}

	@Override
	public void execution() {

		super.execution();

		if (this.getScan() != null) {

			nu.pattern.OpenCV.loadLocally();
			src = Imgcodecs.imread(ScanManager.path + this.getScan().getPath());

			// Indique la cascade de Haar à utiliser pour reconnaître le visage sur la photo
			// d'identité.
			CascadeClassifier classifier = new CascadeClassifier(ScanManager.path + "lbpcascade_frontalface.xml");

			MatOfRect faceDetections = new MatOfRect();
			classifier.detectMultiScale(src, faceDetections, 1.2, 3);

			// Coin supérieur gauche du visage.
			int startX = 0;
			int startY = 0;
			// Coin inférieur droit du visage.
			int endX = 0;
			int endY = 0;

			int size = 0;

			// Récupère le plus grand visage détecté par la cascade de Haar.
			for (Rect rect : faceDetections.toArray()) {
				if (rect.width * rect.height > size) {
					startX = rect.x;
					startY = rect.y;
					endX = rect.x + rect.width;
					endY = rect.y + rect.height;
					size = rect.width * rect.height;
				}
			}

			int width = this.getWidth();
			int height = this.getHeight();

			int pixels = 0; // Nombre de pixels dans le cadre entourant le visage détecté.
			int colorsGuilloche = 0; // Nombre de pixels de couleur correspondante à celle des guilloches.
			int couleur = 0; // Nombre de pixels de couleurs, pour voir si la photo est en couleur.

			ArrayList<Point> guilloches = new ArrayList<Point>();

			// On parcourt le cadre à la recherche des pixels composants les guilloches.
			for (int col = 0; col < width; col++) {

				for (int row = 0; row < height; row++) {

					// On récupère la couleur du pixel.
					Color color = this.get(col, row);
					int r = color.getRed();
					int g = color.getGreen();
					int b = color.getBlue();

					// On convertit cette couleur au format HSB (Teinte Saturation Lumière)
					float[] hsb = new float[3];
					Color.RGBtoHSB(r, g, b, hsb);
					float deg = hsb[0] * 360;
					float sat = hsb[1] * 100;
					float brightness = hsb[2] * 100;

					this.set(col, row, color);
					if (col > startX && col < endX) {
						if (row > startY && row < endY) {
							pixels++;

							if (brightness > 10 && sat > 10) {
								couleur++;

							}
							// Si le pixel est de couleur correspondante à celle des guilloches alors on
							// incrémente "colors" et on affiche un point bleu à son emplacement.
							if (((deg >= 200 && deg <= 348 ) && brightness > 40 && sat >=4)  
								/*||
									(deg >= 300 && deg <= 316  && brightness > 65 && sat > 6)  ||
									(deg >= 300 && deg <= 313  && brightness > 48 && sat > 5)  ||
									(deg >= 200 && deg <= 217  && brightness >=64 && (sat > 4) )*/
									){
								colorsGuilloche++;
								guilloches.add(new Point(col, row));
							}
							/*if (deg >= 155 && deg < 260 && brightness > 5 && sat > 2) {
								colorsGuilloche++;
								guilloches.add(new Point(col, row));
							}*/

							if (brightness > 100)
								System.err.println("brightness = " + brightness);
							if (sat > 100)
								System.err.println("saturation = " + sat);
						}
					}

				}
			}

			if (couleur < (pixels * 0.5)) {
				// Affiche un cadre vert autour du visage détecté si la couleur est correcte
				Imgproc.rectangle(src, new Point(startX, startY), new Point(endX, endY), new Scalar(0, 255, 0), 3);
			} else {
				// Affiche un cadre rouge autour du visage détecté s'il est en couleurs
				Imgproc.rectangle(src, new Point(startX, startY), new Point(endX, endY), new Scalar(0, 0, 255), 3);
			}

			Scalar couleurGuilloche = null;
			if ((colorsGuilloche > (pixels * 0.03)) && (colorsGuilloche < (pixels * 0.40))) {
				// Guilloches correctes donc vertes
				couleurGuilloche = new Scalar(0, 255, 0);
				System.out.println("Bon");
			} else {
				// Guilloches incorrectes donc rouges
				couleurGuilloche = new Scalar(0, 0, 255);
				System.out.println("pas bon");
			}
			for (Point point : guilloches) {
				Imgproc.rectangle(src, point, point, couleurGuilloche, 1);
			}

			// Créer le fichier de rendu.
			String facePath = this.getScan().getPath() + "-faces" + "." + this.getScan().getType();
			this.getResponse().put("resultPath", facePath);
			Imgcodecs.imwrite(ScanManager.path + facePath, src);
			ScanManager.delete(this.getScan().getPath());

			System.out.println("Pixels guilloches : " + colorsGuilloche);
			System.out.println("Pixels couleur : " + couleur);
			System.out.println("Pixels total : " + pixels);

			// Détermine si les guilloches sont valables ou non.
			this.setResult((colorsGuilloche > (pixels * 0.07)) && (colorsGuilloche < (pixels * 0.40))
					&& (couleur < (pixels * 0.3)));
			borderingImage(src);
		}
	}

	@Override
	public String toString() {
		return "Titre de sejour français";
	}
	
	public void borderingImage(Mat image) {
		Scalar test;
		if (this.getResult()==true) {
			test = new Scalar( 0, 255, 0);
		}else {
			test = new Scalar( 0, 0, 255);
		}
		
		Core.copyMakeBorder( image, image, 20, 20, 20, 20, Core.BORDER_CONSTANT, test);
	}
}

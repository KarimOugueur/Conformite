package source.detection.types.france;

import org.opencv.core.*;
import org.opencv.core.Point;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;

import source.detection.Detection;
import source.interfaces.detection.IDetection;
import source.utlities.uploader.Uploader;

import java.awt.*;
import java.io.File;

public class FranceIdentityDetection extends Detection implements IDetection {

	public FranceIdentityDetection() {
		super();
	}

	public FranceIdentityDetection(File file) {
		super(file);
	}

	@Override
	public void execution() {

		super.execution();

		if (this.getUploaded() != null) {

			nu.pattern.OpenCV.loadLocally();
			Mat src = Imgcodecs.imread(Uploader.path + this.getUploaded().getPath());

			// Indique la cascade de Haar à utiliser pour reconnaître le visage sur la photo
			// d'identité.
			CascadeClassifier classifier = new CascadeClassifier(Uploader.path + "lbpcascade_frontalface.xml");

			MatOfRect faceDetections = new MatOfRect();
			classifier.detectMultiScale(src, faceDetections);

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
					startX = rect.x - 15;
					startY = rect.y - 30;
					endX = rect.x + rect.width + 15;
					endY = rect.y + rect.height + 30;
					size = rect.width * rect.height;
				}

				// Affiche un cadre rouge autour du visage détecté.
				Imgproc.rectangle(src, new Point(rect.x, rect.y), new Point(rect.x + rect.width, rect.y + rect.height),
						new Scalar(0, 0, 255), 3);

			}

			int width = this.getWidth();
			int height = this.getHeight();

			int pixels = 0; // Nombre de pixels dans le cadre entourant le visage détecté.
			int colors = 0; // Nombre de pixels de couleur correspondante à celle des guilloches.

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
					float value = hsb[2] * 100;

					this.set(col, row, color);
					if (col > startX && col < endX) {
						if (row > startY && row < endY) {
							pixels++;

							// Si le pixel est de couleur correspondante à celle des guilloches alors on
							// incrémente "colors" et on affiche un point bleu à son emplacement.
							if (deg >= 150 && deg < 210 && value > 20 && sat > 5) {
								colors++;
								Imgproc.rectangle(src, new Point(col, row), new Point(col, row), new Scalar(255, 0, 0),
										1);
							}
						}
					}

				}
			}

			// Créer le fichier de rendu.
			String facePath = this.getUploaded().getPath() + "-faces" + "." + this.getUploaded().getType();
			this.getResponse().put("resultPath", facePath);
			Imgcodecs.imwrite(Uploader.path + facePath, src);
			Uploader.delete(this.getUploaded().getPath());

			System.out.println(width * height); // Affiche la taille de la carte scannée.
			System.out.println(pixels); // Affiche le nombre de pixel dans le cadre rouge.
			System.out.println(colors); // Affiche le nombre de pixel de la bonne couleur.

			// Détermine si les guilloches sont valables ou non.
			this.setResult((colors > (pixels * 0.15)) && (colors < (pixels * 0.40)));
		}
	}

	@Override
	public String toString() {
		return "Carte d'identité française";
	}

}

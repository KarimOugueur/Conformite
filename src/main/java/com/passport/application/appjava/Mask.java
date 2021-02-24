package com.passport.application.appjava;

import com.recognition.software.jdeskew.ImageDeskew;
import org.opencv.core.*;
import org.opencv.core.Point;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mask {

	// Définition d'un angle minimum pour le test d'alignement
	private static final double MINIMUM_DESKEW_THRESHOLD = 0.7;
	private static Map<String, List<Integer>> listCoordonate;

	private Mask() {
	}

	public static JLabel run(JLabel source) throws Exception {

		JOptionPane popup = new JOptionPane();
		popup.setName("test");
		JLabel frame = new JLabel();
		
		String doc = displayAvailablesMask();
		
		// Appel de la fonction createCoordinateList
		// Permet de créer une liste à deux dimensions contenant toutes les coordonnées
		// nécessaire à la création de masque -> (y-, y+, x-, y+)
		listCoordonate = createCoordinateList(doc);

		//
		Image image = ((ImageIcon) source.getIcon()).getImage();

		// Création d'un objet BufferedImage depuis l'image uploadé afin d'en extraire
		// ses données
		BufferedImage biImage = (BufferedImage) image;

		// Conversion de l'image en matrice
		Mat matImage = Tool.bufferedImageToMat(biImage);

		// Appel de la fonction createMask afin de créer un masque pour isoler les
		// champs à tester
		// Retourne une matrice correspondant au masque
		Mat mask = createMask(matImage);

		// Appel de la fonction getSub permettant de découper le masque pour en extraire
		// les matrices correspondant à chaque champ
		ArrayList<Mat> matChamps = getSub(mask);

		// Appel de la fonction matToBuff
		// Permet de convertir chaque matrice correspondant aux champs en BufferedImage
		// Renvoi une liste d'objet Buffobj(bi)
		ArrayList<Buffobj> listeBuffobj = matToBuff(matChamps);

		// Appel de la fonction Alignement qui vérifie que le texte de chaque champs n'a
		// pas d'inclinaison
		// Renvoi la liste d'objet Buffobj(bi, angle) qui correspond aux champs incliné
		ArrayList<Buffobj> testA = alignement(listeBuffobj);

		// Appel de la fonction Decalage qui vérifie si un des champs est décalé par
		// rapport aux autres (sur l'absisse x)
		// Renvoi la liste d'objet Buffobj(bi, x) qui correspond aux champs décallé
		ArrayList<Buffobj> testD = decalage(listeBuffobj);

		// Teste si la liste issue du test d'Alignement est vide
		// Si la liste contient des élements alors le résultat du test est négatif
//		if (!testA.isEmpty()) {
//			JOptionPane.showMessageDialog(popup, "Test D'Alignement échoué, Document non valide !", "Echec",
//					JOptionPane.ERROR_MESSAGE);
//
//			// Affiche le premier champ en erreur
//			return Tool.getJLabel(frame, Tool.bufferedImageToMat(testA.get(0).getBufferedImage()));
//		}
//
//		// Teste si la liste issue du test de Décalage est vide
//		// Si la liste contient des élements alors le résultat du test est négatif
//		if (!testD.isEmpty()) {
//			JOptionPane.showMessageDialog(popup, "Test de Décalage échoué, Document non valide !", "Echec",
//					JOptionPane.ERROR_MESSAGE);
//
//			// Affiche le premier champ en erreur
//			return Tool.getJLabel(frame, Tool.bufferedImageToMat(testD.get(0).getBufferedImage()));
//		}
		JOptionPane.showMessageDialog(popup, "Tous les tests ont été réalisés avec succes. Le document est valide",
				"Réussite", JOptionPane.ERROR_MESSAGE);

		// Si les résultats des tests sont positifs alors on renvoi
		//return Tool.getJLabel(frame, mask);
		//Mat retMask = createReturnMask(matImage);
		//Mat retMask = createReturnOneTest(matImage, testA,listeBuffobj);
		Mat retMask = createReturnRedMask(matImage, testA,testD, listeBuffobj);
		//Mat retMask2 = createReturnRedMask(retMask, testD, listeBuffobj);
		return Tool.getJLabel(frame, retMask);
	}

	private static String displayAvailablesMask() {
		WindowManager window = new WindowManager(new JFrame());
		window.addFilter(new FileTypeFilter(".json", "json File") );
		return window.openDocument("Mask");
	}

	// Génère une liste de liste de int contenant les coordonnées des champs
	static Map<String, List<Integer>> createCoordinateList(String document) {
		return Tool.readFile(document);
	}

	// Dessine le masque sur l'image
	public static Mat createMask(Mat image) {
		// Création d'une matrice tampon ayant les dimensions de l'image
		Mat dst = new Mat(image.rows(), image.cols(), CvType.CV_8UC1);

		// Conversion de l'image en matrice
		image = Tool.convertMat(image);

		// Application de deux filtres afin de tranformer l'image en noir et blanc et
		// faire ressortir le texte
		// les filtres sont appliqués sur la matrice tampon
		Imgproc.adaptiveThreshold(image, dst, 125, Imgproc.ADAPTIVE_THRESH_MEAN_C, Imgproc.THRESH_BINARY, 11, 12);

		// Création d'une matrice aux mêmes dimensions qui servira de masque
		Mat mask = new Mat(image.rows(), image.cols(), CvType.CV_8UC1, Scalar.all(0));

		// Applique des rectangles autour des champs selon des coordonnées bien précises
		// calculer en dehors de l'application
		
		for(Map.Entry m : listCoordonate.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			Imgproc.rectangle(mask, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(255,255,255), -1, 8, 0);
		}
		
		// Création d'une nouvelle matrice
		Mat cropped = new Mat();

		// Applique les filtres et créer une matrice uniquement avec les champs à tester
		dst.copyTo(cropped, mask);
		return cropped;
	}
	
//Mask avc les contours verts
	public static Mat createReturnMask(Mat image) {
		// Création d'une matrice tampon ayant les dimensions de l'image
		Mat dst = new Mat(image.rows(), image.cols(), CvType.CV_8UC1);

		
		for(Map.Entry m : listCoordonate.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0, 255, 0));
		}
		
		return image;
	}
	
	public static Mat createReturnRedMask(Mat image, ArrayList<Buffobj> errorA, ArrayList<Buffobj> errorD, ArrayList<Buffobj> lBo) {
		// Création d'une matrice tampon ayant les dimensions de l'image
		Mat dst = new Mat(image.rows(), image.cols(), CvType.CV_8UC1);

		if(errorA.isEmpty()) {
		for(Map.Entry m : listCoordonate.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0,255,0), 2, 1, 0);
		}
		} else {
			int count=0;
			boolean red = false;
			for(Map.Entry m : listCoordonate.entrySet()) {
				red= false;
				List<Integer> values = (List<Integer>) m.getValue();
				for(Buffobj test : errorA) {
					if (test.equals(lBo.get(count))){
						Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0,0,255), 2, 1, 0);
						red = true;
					}
				}
				count++;
				if(!red) {
				Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0,255,0), 2, 1, 0);
				}
		}
	}
		if(errorD.isEmpty()) {
		for(Map.Entry m : listCoordonate.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0,255,0), 2, 1, 0);
		}
		} else {
			int count=0;
			boolean red = false;
			for(Map.Entry m : listCoordonate.entrySet()) {
				red= false;
				List<Integer> values = (List<Integer>) m.getValue();
				for(Buffobj test : errorD) {
					if (test.equals(lBo.get(count))){
						Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0,0,255), 2, 1, 0);
						red = true;
					}
				}
				count++;
				if(!red) {
				Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)), new Scalar(0,255,0), 2, 1, 0);
				}
		}
	}
		return image;
	}
	
	public static Mat createReturnOneTest(Mat image, ArrayList<Buffobj> error, ArrayList<Buffobj> lBo) {
		// Création d'une matrice tampon ayant les dimensions de l'image
		Mat dst = new Mat(image.rows(), image.cols(), CvType.CV_8UC1);

		if (error.isEmpty()) {
			System.out.println("Ah le batard");
			for (Map.Entry m : listCoordonate.entrySet()) {
				List<Integer> values = (List<Integer>) m.getValue();

				Imgproc.rectangle(image, new Point(values.get(2), values.get(0)),
						new Point(values.get(3), values.get(1)), new Scalar(0, 255, 0), 2, 1, 0);
			}
		} else {
			// ArrayList<Mat> matChamps = getSub(createMask());
			System.out.println("yo");
			int count = 0;
			System.out.println("lbo : " + lBo.toString());
			System.out.println("error : " + error.toString());
			boolean red = false;
			for (Map.Entry m : listCoordonate.entrySet()) {
				red = false;
				List<Integer> values = (List<Integer>) m.getValue();
				for (Buffobj test : error) {
					if (test.equals(lBo.get(count))) {
						System.out.println("Erreur");
						// Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new
						// Point(values.get(3), values.get(1)), new Scalar(0, 0, 255));
						Imgproc.rectangle(image, new Point(values.get(2), values.get(0)),
								new Point(values.get(3), values.get(1)), new Scalar(0, 0, 255), 2, 1, 0);
						red = true;
					}
				}
				count++;
				if (!red) {
					// Imgproc.rectangle(image, new Point(values.get(2), values.get(0)), new
					// Point(values.get(3), values.get(1)), new Scalar(0, 255, 0));
					Imgproc.rectangle(image, new Point(values.get(2), values.get(0)),
							new Point(values.get(3), values.get(1)), new Scalar(0, 255, 0), 2, 1, 0);
				}
			}
		}
		return image;
	}

	// Fonction permettant de retourner une liste de matrice correspondant à chaque
	// champs défini dans le masque depuis la liste des coordonnées
	public static ArrayList<Mat> getSub(Mat src) {

		// Création d'une liste de matrice
		ArrayList<Mat> subMats = new ArrayList<>();

		// Boucle la liste des coordonnées de chaque champs
		for (Map.Entry m : listCoordonate.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			// Création de matrices selon les coordonnées x,y de chaque champs
			Mat subMat = src.submat(values.get(0), values.get(1), values.get(2), values.get(3));

			// Ajout de matrice dans la liste créer auparevent
			subMats.add(subMat);
		}

		return subMats;
	}

	// Fonction permettant de convertir des matrices en BufferedImage
	private static ArrayList<Buffobj> matToBuff(ArrayList<Mat> listMat) throws Exception {

		// Création d'e matrice de Bytes
		MatOfByte mob = new MatOfByte();

		// Création d'une liste d'objets Buffobj
		ArrayList<Buffobj> listBi = new ArrayList<>();

		// Parcours la liste de matrice en entrée
		for (Mat mat : listMat) {

			// Conversion des matrices en image puis en Bufferedimage
			Imgcodecs.imencode(".jpg", mat, mob);
			byte[] ba = mob.toArray();
			BufferedImage bi = ImageIO.read(new ByteArrayInputStream(ba));

			// Création d'un objet Buffobj(bi) contenant la Bufferedimage créee plus haut
			Buffobj bo = new Buffobj(bi);

			// Ajout de l'objet à la liste
			listBi.add(bo);
		}
		return listBi;
	}

	// Fonction pour tester si un champs est incliné
	public static ArrayList<Buffobj> alignement(ArrayList<Buffobj> listeBuffobj) {

		// Création d'une liste d'objets Buffobj
		ArrayList<Buffobj> listeInvalide = new ArrayList<>();
		ArrayList<Buffobj> listeInvalideRed = new ArrayList<>(); // pr cadre rouge

		// Parcours la liste des objets Buffobj en entrée
		for (Buffobj bo : listeBuffobj) {

			// Création d'un objet ImageDeskew qui permet de calculer l'inclinaison
			// ImageDeskew est une classe de Tess4j
			ImageDeskew id = new ImageDeskew(bo.getBufferedImage());

			// Retourne l'angle d'inclinaison
			double angle = id.getSkewAngle();

			// Test si l'angle est supérieur ou inférieur à la variable défini au début
			if ((angle > MINIMUM_DESKEW_THRESHOLD || angle < -(MINIMUM_DESKEW_THRESHOLD))) {

				// Si l'angle est différent alors on créer un objet Buffobj(bi, angle) avec
				// l'image et la valeur de l'angle
				Buffobj bofalse = new Buffobj(bo.getBufferedImage(), angle);

				// On ajoute cette objet à la liste invalide
				listeInvalide.add(bofalse);
				listeInvalideRed.add(bo); // pr cadre rouge
			}
		}
		// Renvoie la liste contenant tous les champs qui ne passent pas le test
		//return listeInvalide;
		return listeInvalideRed; // pr cadre rouge
	}

	// Fonction pour tester le décalage entre la premiere lettre et le bord gauche
	// du masque
	// avec en entrée la liste des champs à tester
	public static ArrayList<Buffobj> decalage(ArrayList<Buffobj> listeBuffobj) {

		// Création d'une liste d'objet Buffobj
		ArrayList<Buffobj> listBo = new ArrayList<>();

		// Boucle la liste en entrée
		for (Buffobj bo : listeBuffobj) {

			// Variables contenant les dimensions du champs à tester
			final int xMin = bo.getBufferedImage().getMinX();
			final int yMin = bo.getBufferedImage().getMinY();
			final int xMax = xMin + bo.getBufferedImage().getWidth();
			final int yMax = yMin + bo.getBufferedImage().getHeight();

			// Parcours les pixels du champs à tester pour trouver les pixels noirs
			// correspondant au texte
			int x = xMax;
			for (int i = xMin; i < xMax; i++) {
				for (int j = yMin; j < yMax; j++) {
					int pixel = bo.getBufferedImage().getRGB(i, j);

					// Teste la couleur du pixel

					// si le pixel est noir alors il s'agit de texte
					if ((pixel & 0x00FFFFFF) == 0 && x > i) {
						// Permet de trouver la coordonnée x du premier pixel noir
						x = i;
					}
				}
			}

			// Création d'un objet Buffobj(bi, x) contenant le champ et la coordonnée x du
			// premier pixel noir
			Buffobj bo2 = new Buffobj(bo.getBufferedImage(), x);

			// Ajoute l'objet crée dans une liste
			listBo.add(bo2);
		}

		// Création d'une liste d'objets Buffobj
		ArrayList<Buffobj> listeInvalide = new ArrayList<>();
		ArrayList<Buffobj> listeInvalideRed = new ArrayList<>(); // pr cadre rouge

		// Boucle la liste des Buffobj de la liste biliste
		// la variable a contient la coordonnée x du premier pixel noir du premier
		// champs à tester
		int xPos = listBo.get(0).getX();
		for (int i = 1; i < listBo.size(); i++) {

			// Si la coordonnée x du premier pixel noir est inférieure ou supérieure à a
			// alors ce champ est décallé. Il est donc ajouter à la liste invalide
			if (listBo.get(i).getX() > (xPos + 1)) {
				listeInvalide.add(listBo.get(i));
				listeInvalideRed.add(listeBuffobj.get(i)); // pr cadre rouge
				
			}
			if (listBo.get(i).getX() < (xPos - 1)) {
				listeInvalide.add(listBo.get(i));
				listeInvalideRed.add(listeBuffobj.get(i)); // pr cadre rouge
			}
		}

		// Renvoie une liste d'objet Buffobj contenant les champs décaler et donc non
		// valide
		//return listeInvalide;
		return listeInvalideRed; // pr cadre rouge
	}
}

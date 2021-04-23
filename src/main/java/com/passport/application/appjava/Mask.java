package com.passport.application.appjava;

import com.recognition.software.jdeskew.ImageDeskew;
import org.opencv.core.Point;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Classe Masque qui vérfie l'alignement et le décalage
 * @author
 *
 */
public class Mask {

	// Définition d'un angle minimum pour le test d'alignement
	private static final double MINIMUM_DESKEW_THRESHOLD = 0.7;
	private static Map<String, List<Integer>> listCoordonate;
	// definition des chemin des mask json
	private static final String mask_scanne_telephone = "Mask/TitreSejour_scannerAvecTelephone.json";
	private static final String mask_scanne_imprimante = "Mask/titreSejour_PourLesImpremantes.json";
	private static final String mask_carte_neerlandaise = "Mask/Carte_ID_Neerlandaise.json";
	
	public static boolean hasBeenAnalizing = false;

	private Mask() {
	}

	/**
	 * Faire des traitement d'analyses sur l'image
	 *
	 * @param source : label source
	 * @return
	 * @throws Exception : exception générée
	 */
	public static JLabel run(JLabel source, String type) {

		JOptionPane popup = new JOptionPane();
		popup.setName("test");
		JLabel frame = new JLabel();

		// Appel de la fonction displayAvailablesMask
		// Permet de créer une liste à deux dimensions contenant toutes les coordonnées
		// nécessaire à la création de masque -> (y-, y+, x-, y+)
		listCoordonate = displayAvailablesMask(type);

		// L'image est transformée en icon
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
		if (!testA.isEmpty()) {
			JOptionPane.showMessageDialog(popup, "Test D'Alignement échoué, Document non valide !", "Echec",
					JOptionPane.ERROR_MESSAGE);
		}

		// Teste si la liste issue du test de Décalage est vide
		// Si la liste contient des élements alors le résultat du test est négatif
		if (!testD.isEmpty()) {
			JOptionPane.showMessageDialog(popup, "Test de Décalage échoué, Document non valide !", "Echec",
					JOptionPane.ERROR_MESSAGE);
		}

		// Il n'y a pas d'erreurs
		if (testD.isEmpty() && testA.isEmpty()) {
			JOptionPane.showMessageDialog(popup, "Tous les tests ont été réalisés avec succes. Le document est valide",
					"Réussite", JOptionPane.ERROR_MESSAGE);
		}
		// Si les résultats des tests sont positifs alors on renvoi
		Mat retMask = createReturnRedMask(matImage, testA, testD, listeBuffobj);
		hasBeenAnalizing = true;

		return Tool.getJLabel(frame, retMask);
	}

	/**
	 * fonction permettant de créer la liste de coordonées de cahque masque à partir
	 * du type de masque
	 * 
	 * @param typeMask : type de masque ( titre de séjour, carte identité
	 *                 neerlandaise
	 * @return la liste de coordonées du masque
	 */
	public static Map<String, List<Integer>> displayAvailablesMask(String typeMask) {
		switch (typeMask) {
		case "Scanné avec téléphone":
			return createCoordinateList(mask_scanne_telephone);
		case "Scanné avec imprimante":
			return createCoordinateList(mask_scanne_imprimante);
		case "Carte d'identité Neerlandaise":
			return createCoordinateList(mask_carte_neerlandaise);
		}
		return null;
	}

	/**
	 * fonction permettant de générer une liste de liste de int contenant les
	 * coordonnées des champss
	 * 
	 * @param document : le chemin du document ( pièce identité)
	 * @return une liste de liste de int contenant les coordonnées des champs
	 */

	static Map<String, List<Integer>> createCoordinateList(String document) {
		return Tool.readJsonFile(document);
	}

	/**
	 * Dessine le masque sur l'image
	 * @param image : image à dessiner
	 * @return l'image du masque
	 */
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

		for (Map.Entry m : listCoordonate.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			Imgproc.rectangle(mask, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)),
					new Scalar(255, 255, 255), -1, 8, 0);
		}
		// Création d'une nouvelle matrice
		Mat cropped = new Mat();

		// Applique les filtres et créer une matrice uniquement avec les champs à tester
		dst.copyTo(cropped, mask);
		return cropped;
	}


	/**
	 * Fonction createMask utilisée pour les tests
	 * @param image : matrice de l'image
	 * @param listeCoord : liste des coordonnées  du masque
	 * @return une matrice de l'image
	 */
	public static Mat createMask(Mat image, Map<String, List<Integer>> listeCoord) {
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

		for (Map.Entry m : listeCoord.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			Imgproc.rectangle(mask, new Point(values.get(2), values.get(0)), new Point(values.get(3), values.get(1)),
					new Scalar(255, 255, 255), -1, 8, 0);
		}

		// Création d'une nouvelle matrice
		Mat cropped = new Mat();

		// Applique les filtres et créer une matrice uniquement avec les champs à tester
		dst.copyTo(cropped, mask);
		return cropped;
	}

	/**
	 *
	 * @param image  matrice d'image
	 * @param errorA liste d'erreurs d'alignements
	 * @param errorD liste d'erreurs décalages
	 * @param lBo    liste de buffer d'objet correspondant à chaque champ text
	 * @return tous les champs échoués, entouré avec un rectangle rouge ( soit
	 *         décalage et alignement)
	 */
	public static Mat createReturnRedMask(Mat image, ArrayList<Buffobj> errorA, ArrayList<Buffobj> errorD,
			ArrayList<Buffobj> lBo) {
		// Création d'une matrice tampon ayant les dimensions de l'image
		Mat dst = new Mat(image.rows(), image.cols(), CvType.CV_8UC1);

		int index = 0;
		for (Map.Entry m : listCoordonate.entrySet()) {
			Buffobj obj = lBo.get(index);
			List<Integer> values = (List<Integer>) m.getValue();
			if (errorD.contains(obj) || errorA.contains(obj)) {
				Imgproc.rectangle(image, new Point(values.get(2), values.get(0)),
						new Point(values.get(3), values.get(1)), new Scalar(0, 0, 255), 2, 1, 0);
			} else {
				Imgproc.rectangle(image, new Point(values.get(2), values.get(0)),
						new Point(values.get(3), values.get(1)), new Scalar(0, 255, 0), 2, 1, 0);
			}
			index++;
		}
		return image;
	}

	/**
	 *  Fonction permettant de retourner une liste de matrice correspondant à chaque
	 *  champs défini dans le masque depuis la liste des coordonnées
	 * @param src : matrice source
	 * @return une liste de matrice des champs
	 */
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

	/**
	 *  Même fonction pour les tests
	 *  champs défini dans le masque depuis la liste des coordonnées
	 * @param src : matrice source
	 * @return une liste de matrice des champs
	 */
	public static ArrayList<Mat> getSub(Mat src, Map<String, List<Integer>> listeCoord) {

		// Création d'une liste de matrice
		ArrayList<Mat> subMats = new ArrayList<>();

		// Boucle la liste des coordonnées de chaque champs
		for (Map.Entry m : listeCoord.entrySet()) {
			List<Integer> values = (List<Integer>) m.getValue();
			// Création de matrices selon les coordonnées x,y de chaque champs
			Mat subMat = src.submat(values.get(0), values.get(1), values.get(2), values.get(3));

			// Ajout de matrice dans la liste créer auparevent
			subMats.add(subMat);
		}

		return subMats;
	}

	/**
	 * Fonction permettant de convertir des matrices en BufferedImage
	 *
	 * @param listMat : liste des matrices à convertir
	 * @return liste de bufferImgade ( chaque bufferedImage correspond à une
	 *         matrice)
	 * @throws Exception : 
	 */
	public static ArrayList<Buffobj> matToBuff(ArrayList<Mat> listMat) {

		// Création d'e matrice de Bytes
		MatOfByte mob = new MatOfByte();

		// Création d'une liste d'objets Buffobj
		ArrayList<Buffobj> listBi = new ArrayList<>();

		// Parcours la liste de matrice en entrée
		for (Mat mat : listMat) {
			// Conversion des matrices en image puis en Bufferedimage
			Imgcodecs.imencode(".jpg", mat, mob);
			byte[] ba = mob.toArray();
			BufferedImage bi = null;
			try {
				bi = ImageIO.read(new ByteArrayInputStream(ba));
			} catch (IOException e) {
				e.printStackTrace();
			}

			// Création d'un objet Buffobj(bi) contenant la Bufferedimage créee plus haut
			Buffobj bo = new Buffobj(bi);

			// Ajout de l'objet à la liste
			listBi.add(bo);
		}
		return listBi;
	}

	/**
	 * foction pemettant de tester si un champs est incliné
	 *
	 * @param listeBuffobj : liste buffer d'images ( chaque beffer correspond à un
	 *                     champ)
	 * @return 
	 */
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
		// return listeInvalide;
		return listeInvalideRed; // pr cadre rouge
	}

	/**
	 * Fonction pour tester le décalage entre la premiere lettre et le bord gauche
	 * du masque, avec en entrée la liste des champs à tester
	 *
	 * @param listeBuffobj : listes des buffers dimage correspondant aux champs text
	 * @return tous les champs décalés
	 */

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
		// validé
		// return listeInvalide;
		return listeInvalideRed; // pr cadre rouge
	}
}

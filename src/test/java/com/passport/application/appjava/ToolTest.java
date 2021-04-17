package com.passport.application.appjava;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.imageio.ImageIO;

import org.junit.Assert;
import org.junit.Test;

public class ToolTest {

	/**
	 * Test de lecture des fichiers
	 * 
	 * @author DERLON
	 */
	/* @Test
	public void testReadFile() {
		Boolean res = true;
		int nbTextCarteNeerlandaise = 8; 
		String nameFile = "./Mask/Carte_ID_Neerlandaise.json";
		// on créer un map avec en clé le nom des champs et en valeur les coordonées du cadre qui encadre le champs 
		List<Integer> prenom = Arrays.asList(287, 324, 384, 706);
		List<Integer> nom = Arrays.asList(230, 269, 384, 706);
		List<Integer> date = Arrays.asList(527, 560, 384, 706);
	/*	Map<String, List<Integer>> mapFileTest = Map.of("Prénom", prenom,
                "Nom", nom, 
                "Date de naissance", date);
		
		// on lit le fichier json avec les clé et les champs correspondant
		Map<String, List<Integer>> mapFile = Tool.readJsonFile(nameFile);
		
		// on vérifie que les champs récupérer sur le json son équivalent au champs souhaiter
		for (Entry<String, List<Integer>> entryTest : mapFileTest.entrySet()) {
			if (mapFile.containsKey(entryTest.getKey())){
				if (!mapFile.get(entryTest.getKey()).equals(entryTest.getValue())) res = false;
			}else {
				res = false;
			}
		}
		Assert.assertTrue(res);
		Assert.assertEquals(mapFile.size(), nbTextCarteNeerlandaise);
		
		// on lit un notre fichier json
		mapFile = Tool.readJsonFile("./Mask/titreSejour_PourLesImpremantes.json");
		
		// on vérifie que les valeurs sont différentes 
		for (Entry<String, List<Integer>> entryTest : mapFileTest.entrySet()) {
			if (mapFile.containsKey(entryTest.getKey())){
				if (!mapFile.get(entryTest.getKey()).equals(entryTest.getValue())) res = false;
			}else {
				res = false;
			}
		}
		Assert.assertFalse(res);
		
	}
	*/

	/**
	 * Test de resize des images 
	 * 
	 * @author DERLON
	 */
	@Test
	public void testScale() {
		// on récupère une image
		String doc = "./uploads/carte-identite.jpg";
		try {
			 // et on vérifie que la taille de l'image à bien été modifié et correspond à la taille demandé ( 1080 , 720 )
			 BufferedImage myPicture = ImageIO.read(new File(doc));
			 BufferedImage bufImage = Tool.scale(myPicture, 1080, 720);
			 System.out.println(bufImage.getHeight());
			 System.out.println(bufImage.getWidth());
			 Assert.assertEquals(bufImage.getHeight(), 720);
			 Assert.assertEquals(bufImage.getWidth(), 1080);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
		     System.out.println("traitement impossible");
	    }
	}
	
}

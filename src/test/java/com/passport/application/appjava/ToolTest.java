package com.passport.application.appjava;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.imageio.ImageIO;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;

import org.junit.Assert;
import org.junit.Test;

public class ToolTest {

	@Test
	public void testReadFile() {
		Boolean res = true;
		int sizeTitreSejour = 11; 
		String nameFile = "./Mask/TitreSejour.json";
		List<Integer> prenom = Arrays.asList(232, 275, 420, 756);
		List<Integer> nom = Arrays.asList(176, 218, 420, 756);
		List<Integer> date = Arrays.asList(318, 357, 820, 1041);
		Map<String, List<Integer>> mapFileTest = Map.of("Prénom", prenom, 
                "Nom", nom, 
                "Date de naissance", date);
		
		Map<String, List<Integer>> mapFile = Tool.readFile("./Mask/TitreSejour.json");
		
		for (Entry<String, List<Integer>> entryTest : mapFileTest.entrySet()) {
			if (mapFile.containsKey(entryTest.getKey())){
				if (!mapFile.get(entryTest.getKey()).equals(entryTest.getValue())) res = false;
			}else {
				res = false;
			}
		}
		Assert.assertTrue(res);
		Assert.assertEquals(mapFile.size(), sizeTitreSejour);
		
		mapFile = Tool.readFile("./Mask/Carte_ID_Neerlandaise.json");
		
		for (Entry<String, List<Integer>> entryTest : mapFileTest.entrySet()) {
			if (mapFile.containsKey(entryTest.getKey())){
				if (!mapFile.get(entryTest.getKey()).equals(entryTest.getValue())) res = false;
			}else {
				res = false;
			}
		}
		Assert.assertFalse(res);
		
	}
	
	@Test
	public void testScale() {
		String doc = "./uploads/carte-identite.jpg";
		try {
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

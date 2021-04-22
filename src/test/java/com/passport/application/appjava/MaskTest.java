package com.passport.application.appjava;

import org.junit.BeforeClass;
import org.junit.Test;

import org.opencv.core.*;
import org.opencv.core.Mat;

import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.passport.application.appjava.Mask.*;
import  org.junit.Assert;
import org.opencv.core.Point;
import org.opencv.imgproc.Imgproc;

/**
* Test de la classe Masque
*
* @author DURAND
 **/
public class MaskTest {

    private static Map<String, List<Integer>> listCoordonate;

    @BeforeClass
    public static void init() {
        //Load OpenCV
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
        String type = "Carte d'identité Neerlandaise";
        listCoordonate = displayAvailablesMask(type);
    }

    @Test
    public void testCreateMask() throws Exception {
        Image testImage = ImageIO.read(new File("document\\image\\dutch_card_for_test.jpg"));
        BufferedImage biImage = (BufferedImage) testImage;
        Mat matImage = Tool.bufferedImageToMat(biImage);
        Mat mask = createMask(matImage, listCoordonate);

        Mat maskAttendu = new Mat(matImage.rows(), matImage.cols(), CvType.CV_8UC1, Scalar.all(0));

        // Compare la taille du masque obtenu et du masque attendu
        Assert.assertTrue(mask.width()==maskAttendu.width() && mask.height()==maskAttendu.height());

        // Vérifie que les points du masque sont bien sont bien de couleur différentes du reste du masque
        for (Map.Entry m : listCoordonate.entrySet()) {
            List<Integer> values = (List<Integer>) m.getValue();
            double[] grayscale1 = mask.get(values.get(0), values.get(2));
            double[] grayscale2 = mask.get(values.get(1), values.get(3));
            // test valide si la valeur du premier pixel et du dernier pixel correspondant
            // au cadre d'un champs sont de couleur différentes du reste du masque (valeur du pixel != 0.0)
            Assert.assertTrue(grayscale1[0]>0.0 && grayscale2[0]>0.0);
        }
    }


    @Test
    public void testGetSub() throws Exception{
        Image testImage = ImageIO.read(new File("document\\image\\dutch_card_for_test.jpg"));
        BufferedImage biImage = (BufferedImage) testImage;
        Mat matImage = Tool.bufferedImageToMat(biImage);
        Mat mask = createMask(matImage, listCoordonate);
        ArrayList<Mat> matChamps = getSub(mask, listCoordonate);


        //Vérifie que pour chaque champs de la liste de coordonnées, un submask a été créé
        for (Mat submask : matChamps) {

            boolean ok = false;
            for (Map.Entry m : listCoordonate.entrySet()) {
                List<Integer> values = (List<Integer>) m.getValue();

                if ((values.get(3)-values.get(2) == submask.cols()) && (values.get(1)-values.get(0) == submask.rows())) {
                    ok = true;
                    break;
                }
                else ok = false;
            }

            Assert.assertTrue(ok);
        }
    }

    @Test
    public void alignementValide() throws Exception {
        Image testImage = ImageIO.read(new File("document\\image\\dutch_card_for_alnTest.jpg"));
        BufferedImage biImage = (BufferedImage) testImage;
        Mat matImage = Tool.bufferedImageToMat(biImage);
        Mat mask = createMask(matImage, listCoordonate);
        ArrayList<Mat> matChamps = getSub(mask, listCoordonate);
        ArrayList<Buffobj> listeBuffobj = matToBuff(matChamps);
        ArrayList<Buffobj> testA = alignement(listeBuffobj);

        Assert.assertTrue(testA.isEmpty());
    }

    @Test
    public void alignementNonValide() throws Exception {
        Image testImage = ImageIO.read(new File("document\\image\\Alignement_for_test.jpg"));
        BufferedImage biImage = (BufferedImage) testImage;
        Mat matImage = Tool.bufferedImageToMat(biImage);
        Mat mask = createMask(matImage, listCoordonate);
        ArrayList<Mat> matChamps = getSub(mask, listCoordonate);
        ArrayList<Buffobj> listeBuffobj = matToBuff(matChamps);
        ArrayList<Buffobj> testA = Mask.alignement(listeBuffobj);

        Assert.assertTrue(!testA.isEmpty());
    }

    @Test
    public void decalageValide() throws Exception {
        Image testImage = ImageIO.read(new File("document\\image\\dutch_card_for_test.jpg"));
        BufferedImage biImage = (BufferedImage) testImage;
        Mat matImage = Tool.bufferedImageToMat(biImage);
        Mat mask = createMask(matImage, listCoordonate);
        ArrayList<Mat> matChamps = getSub(mask, listCoordonate);
        ArrayList<Buffobj> listeBuffobj = matToBuff(matChamps);
        ArrayList<Buffobj> testD = Mask.decalage(listeBuffobj);

        System.out.println(testImage);
        Assert.assertTrue(testD.isEmpty());
    }

    @Test
    public void decalageNonValide() throws Exception {
        Image testImage = ImageIO.read(new File("document\\image\\Decalage_for_test.jpg"));
        BufferedImage biImage = (BufferedImage) testImage;
        Mat matImage = Tool.bufferedImageToMat(biImage);
        Mat mask = createMask(matImage, listCoordonate);
        ArrayList<Mat> matChamps = getSub(mask, listCoordonate);
        ArrayList<Buffobj> listeBuffobj = matToBuff(matChamps);
        ArrayList<Buffobj> testD = Mask.decalage(listeBuffobj);

        Assert.assertTrue(!testD.isEmpty());
    }
}
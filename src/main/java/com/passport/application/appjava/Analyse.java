package com.passport.application.appjava;

import javax.swing.*;

import com.guilloches.application.FranceIdentityDetection;
import net.sourceforge.tess4j.ITessAPI;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.Word;
import nu.pattern.OpenCV;
import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.highgui.Highgui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Analyse implements ActionListener {
<<<<<<< HEAD
	private final JFrame window;

	private String path = "";

	public Analyse(JFrame window) {
		this.window = window;

	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		try {
			Object e = evt.getSource();
			JMenuItem event = (JMenuItem) e;
			switch (event.getName()) {
			case "COMPLETE":
				buttonActionPerformed(AnalyseType.COMPLETE);
				break;
			case "MASK":
				buttonActionPerformed(AnalyseType.MASK);
				break;
			case "GUILLOCHE":
				buttonActionPerformed(AnalyseType.GUILLOCHE);
				break;
			default:
				break;
			}
		} catch (IOException ex) {
			Logger.getLogger(PrintImage.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	void buttonActionPerformed(AnalyseType type) throws IOException {
		if (window.getContentPane().getComponentCount() > 0) {
			JLabel source = (JLabel) window.getContentPane().getComponent(0);
			window.remove(window.getContentPane().getComponent(0));
			try {
				if (type.equals(AnalyseType.COMPLETE)) {
					System.out.println("Comp");

				} else if (type.equals(AnalyseType.GUILLOCHE)) {

					FranceIdentityDetection fid1 = new FranceIdentityDetection(new File(path));
					fid1.execution();

				} else if (type.equals(AnalyseType.MASK)) {
					window.add(Mask.run(source));
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			window.repaint();
			window.revalidate();
			window.setVisible(true);
		} else {
			JOptionPane.showMessageDialog(null, "Message d'erreur : aucun fichier choisi", "Erreur",
					JOptionPane.ERROR_MESSAGE);
		}
	}
	
	public void setPath(String path) {
		this.path = path;
	}
=======
    private final JFrame window;

    private String path = "";

    public Analyse(JFrame window) {
        this.window = window;

    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        try {
            Object e = evt.getSource();
            JMenuItem event = (JMenuItem) e;
            switch (event.getName()) {
                case "COMPLETE":
                    buttonActionPerformed(AnalyseType.COMPLETE);
                    break;
                case "MASK":
                    buttonActionPerformed(AnalyseType.MASK);
                    break;
                case "GUILLOCHE":
                    buttonActionPerformed(AnalyseType.GUILLOCHE);
                    break;
                default:
                    break;
            }
        } catch (IOException ex) {
            Logger.getLogger(PrintImage.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    void buttonActionPerformed(AnalyseType type) throws IOException {
        if (window.getContentPane().getComponentCount() > 0) {
            JLabel source = (JLabel) window.getContentPane().getComponent(0);
            window.remove(window.getContentPane().getComponent(0));
            try {
                if (type.equals(AnalyseType.COMPLETE)) {
                    //remove noise https://stackoverflow.com/questions/33881175/remove-background-noise-from-image-to-make-text-more-clear-for-ocr
                    //wiki ocr https://tesseract-ocr.github.io/tessdoc/ImproveQuality#rescaling
                    System.out.println("Complète (tesseract pour le moment)");
                    Tesseract ocr = new Tesseract();

                    ocr.setLanguage("tesseract-data/fra");
                    ocr.setTessVariable("user_defined_dpi", "300");
                    ocr.setTessVariable("tessedit_char_whitelist", "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz/.'-°(): <");
                    ocr.setTessVariable("tessedit_write_images", "true");

                    BufferedImage img = (BufferedImage) ((ImageIcon) source.getIcon()).getImage();

                    List<Word> words = ocr.getWords(img, ITessAPI.TessPageIteratorLevel.RIL_WORD);
                    for (Word w : words) {
                        Point point1 = new Point(w.getBoundingBox().x, w.getBoundingBox().y);
                        Point point2 = new Point(w.getBoundingBox().x + w.getBoundingBox().width, w.getBoundingBox().y + w.getBoundingBox().height);
                        System.out.printf("%s [Confidence: %f Point1: %s Point2: %s]%n", w.getText(), w.getConfidence(), point1.toString(), point2.toString());
                    }

                } else if (type.equals(AnalyseType.GUILLOCHE)) {

                    FranceIdentityDetection fid1 = new FranceIdentityDetection(new File(path));
                    fid1.execution();

                    // à changer
                    System.out.println("Piece-: " + fid1.getResult());

                } else if (type.equals(AnalyseType.MASK)) {
                    System.out.println("Mask");
                    window.add(Mask.run(source));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            window.repaint();
            window.revalidate();
            window.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Message d'erreur : aucun fichier choisi", "Erreur",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void setPath(String path) {
        this.path = path;
    }
>>>>>>> 538b0796755bfabe5f4b6b89a2c97165bc5dbe16
}

package Interface;

import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;

import com.passport.application.appjava.Tool;

import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Classe PrintImage pour l'affichage d'une image
 * @author Jouvin
 *
 */
public class PrintImage {
	static private JLabel frame = new JLabel();

	private PrintImage() {
	}

	/**
     * Affichage d'une image sur la fenêtre
     * @param filePath
     * @return le nouveau JLabel qui sert d'affichage
     */
	public static JLabel run(String filePath) {
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

		try {
			frame.setSize(screenSize);
			Mat image = Imgcodecs.imread(filePath);

			return Tool.getJLabel(frame, image);
		} catch (Exception ex) {
			Logger.getLogger(PrintImage.class.getName()).log(Level.SEVERE, null, ex);
		}

		return frame;
	}
	/**
	 * Retourne le JLabel créer à l'ouverture d'une image 
	 * @return JLabel
	 */
	public static JLabel getFrame() {
		return frame;
	}
	
}
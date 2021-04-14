package com.passport.application.appjava;

import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;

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

public class PrintImage {

	private PrintImage() {
	}

	public static JLabel run(String filePath) {
		JLabel frame = new JLabel();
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
}
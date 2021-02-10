package com.passport.application.appjava;

import javax.swing.*;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * Meta-class regroupant les actions utilisateur
 */
public class WindowManager implements ActionListener {
	private final JFileChooser fileChooser;
	private final JFrame window;
	private Analyse an;
	private Dimension dimension;

	public WindowManager(JFrame window, Dimension dimension) {

		// declaration du selecteur de fichier
		fileChooser = new JFileChooser();
		fileChooser.setName("OpenChooser");
		FileTypeFilter filterPng = new FileTypeFilter(".png", "png File");
		FileTypeFilter filterJpeg = new FileTypeFilter(".jpeg", "jpeg File");
		fileChooser.addChoosableFileFilter(filterPng);
		fileChooser.addChoosableFileFilter(filterJpeg);

		// declaration des classes utiles
		this.window = window;
		this.an = new Analyse(window);
		this.dimension = dimension;

	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		try {
			JMenuItem j = (JMenuItem) evt.getSource();
			String command = j.getName();
			buttonActionPerformed(command);
		} catch (IOException ex) {
			Logger.getLogger(PrintImage.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	// method permettant de
	private void buttonActionPerformed(String c) throws IOException {
		String comp = AnalyseType.COMPLETE.toString();
		switch (c) {
		case "Open":
			OpenDocument();
			an.setPath(RetrivesPath());
			
			break;
		case "Close":
			CloseWindow();
			break;
		case "COMPLETE":
			an.buttonActionPerformed(AnalyseType.COMPLETE);
			break;
		case "MASK":
			an.buttonActionPerformed(AnalyseType.MASK);
			break;
		case "GUILLOCHE":

			an.buttonActionPerformed(AnalyseType.GUILLOCHE);
			break;
		}
	}

	private void OpenDocument() {
		if (fileChooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
			String selectedFile = fileChooser.getSelectedFile().getAbsolutePath();
			if (window.getContentPane().getComponentCount() > 0)
				window.getContentPane().remove(0);
			window.add(PrintImage.run(selectedFile, dimension));
			window.repaint();
			window.revalidate();
			window.setVisible(true);
		}

	}

	/**
	 * Recuperer pathfile du ficher importer
	 */
	public String RetrivesPath() {

		return fileChooser.getSelectedFile().getAbsolutePath();

	}

	private void CloseWindow() {
		this.window.dispose();
	}
}

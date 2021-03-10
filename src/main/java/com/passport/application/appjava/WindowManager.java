package com.passport.application.appjava;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * Meta-class regroupant les actions utilisateur
 */
public class WindowManager implements ActionListener {
	private final JFileChooser fileChooser;
	private final List<String> fileTypeFilterList = new ArrayList();
	private final JFrame window;
	private Analyse an;
	
	public WindowManager() {
		fileChooser = new JFileChooser();
		fileChooser.setName("OpenChooser");
		this.window =  new Window();
	}

	public WindowManager(JFrame window) {

		// declaration du selecteur de fichier
		fileChooser = new JFileChooser();
		fileChooser.setName("OpenChooser");
		initializeFilters();

		// declaration des classes utiles
		this.window = window;
		this.an = new Analyse(window);

	}
	
	public void addFilter(FileTypeFilter filter) {
		fileChooser.addChoosableFileFilter(filter);
		fileTypeFilterList.add(filter.getExtension());
	}

	private void initializeFilters() {
		FileTypeFilter filterPng = new FileTypeFilter(".png", "png File");
		FileTypeFilter filterJpeg = new FileTypeFilter(".jpeg", "jpeg File");
		FileTypeFilter filterJpg = new FileTypeFilter(".jpg", "jpg File");
		fileChooser.addChoosableFileFilter(filterPng);
		fileChooser.addChoosableFileFilter(filterJpeg);
		fileTypeFilterList.add(filterJpeg.getExtension());
		fileTypeFilterList.add(filterPng.getExtension());
		fileTypeFilterList.add(filterJpg.getExtension());
		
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
			String doc = openDocument("document/sejour");
			if (doc != null) {
				displayImage(doc);
				an.setPath(RetrivesPath());
			}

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

	public String openDocument(String location) {
		fileChooser.setCurrentDirectory(new File(location));
		if (fileChooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
			String selectedFile = fileChooser.getSelectedFile().getAbsolutePath();

			boolean valide = false;
			int i = 0;
			while (i < fileTypeFilterList.size() && !valide) {
				valide = selectedFile.endsWith(fileTypeFilterList.get(i));
				i++;
			}

			if (!valide) {
				JOptionPane.showMessageDialog(new JFrame(),
						"Le format de votre fichier n'est pas reconnu par le logiciel.", "Erreur",
						JOptionPane.ERROR_MESSAGE);
				return "";
			}
			return selectedFile;

		}
		return null;
	}

	private void displayImage(String selectedFile) {
		if (window.getContentPane().getComponentCount() > 0)
			window.getContentPane().remove(0);
		window.add(PrintImage.run(selectedFile));
		window.repaint();
		window.revalidate();
		window.setVisible(true);
		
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

package Interface;

import javax.swing.*;

import com.passport.application.appjava.Analyse;
import com.passport.application.appjava.AnalyseType;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Meta-class regroupant les actions utilisateurs
 */
public class WindowManager implements ActionListener {

	private final JFileChooser fileChooser;
	private List<String> fileTypeFilterList = new ArrayList<String>();
	private final JFrame window;
	private Analyse an;

	/**
	 * Constructeur de WindowManager : initialise un FileChooser
	 */
	public WindowManager() {
		// declaration du selecteur de fichier
		fileChooser = new JFileChooser();
		fileChooser.setName("OpenChooser");
		this.window = new Window();
	}

	/**
	 * Constructeur de WindowManager avec paramètre Jframe: initialise un
	 * FileChooser
	 * 
	 * @param window :
	 */
	public WindowManager(JFrame window) {

		// declaration du selecteur de fichier
		fileChooser = new JFileChooser();
		fileChooser.setName("OpenChooser");
		initializeFilters();

		// declaration des classes utiles
		this.window = window;
		this.an = new Analyse(window);
	}

	/**
	 * Ajoute un filtre dans la liste des filtres
	 * 
	 * @param filter : filtre à ajouter
	 */
	public void addFilter(FileTypeFilter filter) {
		fileChooser.addChoosableFileFilter(filter);
		fileTypeFilterList.add(filter.getExtension());
	}

	/**
	 * Initialise la liste des filtres
	 */
	private void initializeFilters() {
		// Les filtres autorisés sont les jpg et les png
		FileTypeFilter filterPng = new FileTypeFilter(".png", "png File");
		FileTypeFilter filterJpeg = new FileTypeFilter(".jpeg", "jpeg File");
		FileTypeFilter filterJpg = new FileTypeFilter(".jpg", "jpg File");
		fileChooser.addChoosableFileFilter(filterPng);
		fileChooser.addChoosableFileFilter(filterJpeg);
		fileTypeFilterList.add(filterJpeg.getExtension());
		fileTypeFilterList.add(filterPng.getExtension());
		fileTypeFilterList.add(filterJpg.getExtension());

	}

	/**
	 * Action lorsque l'on appuye sur le menu
	 */
	@Override
	public void actionPerformed(ActionEvent evt) {
		System.out.println(evt);
		try {
			JMenuItem j = (JMenuItem) evt.getSource();
			String command = j.getName();
			buttonActionPerformed(command);
		} catch (IOException ex) {
			Logger.getLogger(PrintImage.class.getName()).log(Level.SEVERE, null, ex);
		}
	}

	/**
	 * Choix du type d'action
	 * 
	 * @param c : type d'action à réaliser
	 * @throws IOException : exception lancée
	 */
	private void buttonActionPerformed(String c) throws IOException {
		switch (c) {
		// Cas ouverture d'un document
		case "Open":
			String doc = openDocument("document/sejour");
			if (doc != null) {
				displayImage(doc);
				an.setPath(retrivesPath());
			}

			break;
		// Cas fermeture de la fenêtre
		case "Close":
			closeWindow();
			break;
		// Cas analyse complète
		case "COMPLETE":
			an.buttonActionPerformed(AnalyseType.COMPLETE);
			break;
		// Cas analyse masque
		case "MASK":
			an.buttonActionPerformed(AnalyseType.MASK);
			break;
		// Cas analyse guilloches
		case "GUILLOCHE":
			an.buttonActionPerformed(AnalyseType.GUILLOCHE);
			break;
		}
	}

	/**
	 * Sélection de fichier
	 * 
	 * @param location : chemin du fichier
	 * @return le chemin du fichier
	 */
	public String openDocument(String location) {
		fileChooser.setCurrentDirectory(new File(location));
		if (fileChooser.showOpenDialog(window) == JFileChooser.APPROVE_OPTION) {
			String selectedFile = fileChooser.getSelectedFile().getAbsolutePath();

			boolean valide = false;
			int i = 0;
			// Vérification du type de fichier à entrer
			while (i < fileTypeFilterList.size() && !valide) {
				valide = selectedFile.endsWith(fileTypeFilterList.get(i));
				i++;
			}

			// Lancement d'une erreur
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

	/**
	 * Affichage de l'image sur la fenêtre
	 * 
	 * @param selectedFile : fichier sélectionné
	 */
	public void displayImage(String selectedFile) {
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
	public String retrivesPath() {
		return fileChooser.getSelectedFile().getAbsolutePath();
	}

	/**
	 * Fermer la fenêtre
	 */
	public void closeWindow() {
		this.window.dispose();
	}

	/**
	 * Getter du fileChooser
	 * 
	 * @return le fileChooser
	 */
	public JFileChooser getFileChooser() {
		return fileChooser;
	}

	/**
	 * Getter de la liste des filtres
	 * 
	 * @return la liste des filtres non modifiable
	 */
	public List<String> getFileTypeFilterList() {
		return Collections.unmodifiableList(this.fileTypeFilterList);
	}

	/**
	 * Getter JFrame
	 * 
	 * @return la fenêtre
	 */
	public JFrame getWindow() {
		return window;
	}

	/**
	 * Getter analyse
	 * 
	 * @return l'analyse en cours
	 */
	public Analyse getAn() {
		return an;
	}

}

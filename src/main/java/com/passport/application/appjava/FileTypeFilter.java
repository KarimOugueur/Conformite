package com.passport.application.appjava;

import java.io.File;
import javax.swing.filechooser.FileFilter;

/**
 * Classe FileTypeFilter pour les différents types de filtres
 * @author 
 *
 */
public class FileTypeFilter extends FileFilter {

	private String extension;
	private String description;
/**
 * Constructeur à 2 paramètres
 * @param extension : l'extension à ajouter
 * @param description : la description de l'extension
 */
	public FileTypeFilter(String extension, String description) {
		this.extension = extension;
		this.description = description;
	}

	/**
	 * Vérifier si le fichier est accepté
	 */
	@Override
	public boolean accept(File file) {
		if (file.isDirectory()) {
			return true;
		}
		return file.getName().toLowerCase().endsWith(extension);
	}

	/**
	 * Getter de description
	 * 
	 * @return la description
	 */
	public String getDescription() {
		return description + String.format(" (*%s)", extension);
	}

	/**
	 * Getter de l'extension
	 * @return l'extension
	 */
	public String getExtension() {
		return extension;
	}
}
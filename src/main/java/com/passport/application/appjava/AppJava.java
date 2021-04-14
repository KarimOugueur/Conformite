package com.passport.application.appjava;
/**
 * Classe de lancement de l'application
 * @author 
 *
 */
public class AppJava {
	/** 
	 * Fonction principale
	 * @param args : arguments passés (non nécessaires)
	 */
    public static void main(String[] args) {
        run();
    }

    /**
     * Chargement d'une nouvelle fenêtre
     * @return une fenêtre 
     */
    static Window run() {

        return new Window();
    }
}

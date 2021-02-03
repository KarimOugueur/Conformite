package com.passport.application.appjava;

public class AppJava {
    public static void main(String[] args) {
    	Tool.readFile("Mask/Carte.json");
        run();
    }

    static Window run() {
        return new Window();
    }
}

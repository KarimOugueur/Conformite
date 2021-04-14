package com.guilloches.application;

import java.io.File;

public class FranceTitreSejour extends Detection {

	public FranceTitreSejour(File file) {
		super(file);
		minDegGuilloches = 200;
		maxDegGuilloches = 348;
		minSatGuilloches = 4;
		minBrightnessGuilloches = 40;
		maxCouleurVisage = 0.3;
		minCouleurGuilloches = 0.07;
		maxCouleurGuilloches = 0.4;
		cardType = "Titre de séjour français";
	}

}


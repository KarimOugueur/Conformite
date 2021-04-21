package com.guilloches.application;

import java.io.File;

public class FranceIdentityDetection extends Detection {

	public FranceIdentityDetection(File file) {
		super(file);
		minDegGuilloches = 140;
		maxDegGuilloches = 300;
		minSatGuilloches = 5;
		minBrightnessGuilloches = 20;
		maxCouleurVisage = 0.3;
		minCouleurGuilloches = 0.07;
		maxCouleurGuilloches = 0.4;
		cardType = "Carte d'identité française";
	}

}

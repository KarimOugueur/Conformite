package com.guilloches.application;

import java.io.File;

public class FranceDrivingLicence extends Detection {

	public FranceDrivingLicence(File file) {
		super(file);
		minDegGuilloches = 155;
		maxDegGuilloches = 260;
		minSatGuilloches = 2;
		minBrightnessGuilloches = 5;
		maxCouleurVisage = 0.6;
		minCouleurGuilloches = 0.05;
		maxCouleurGuilloches = 0.3;
		cardType = "Permis de conduire français";
	}

}

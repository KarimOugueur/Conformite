package com.passport.application.appjava;

import org.junit.*;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;

import com.guilloches.application.Detection;
import com.guilloches.application.FranceDrivingLicence;
import com.guilloches.application.FranceIdentityDetection;

public class testGuilloches {
	
	@Test
	public void testCorinneBerthierCNI() {
		File file = new File("document/image/CNI-corinne_berthier.jpg");
		Detection detection = new FranceIdentityDetection(file) ;
		detection.execution() ;
		assertTrue(detection.getResult());
	}

	@Test
	public void testFlorianePermis() {
		File file = new File("document/image/Permis_Floriane.png");
		Detection detection = new FranceDrivingLicence(file) ;
		detection.execution() ;
		assertTrue(detection.getResult());
	}
	
	
	@Test
	public void testCNIsansGuilloches() {
		File file = new File("document/image/CNI-sans-guilloches.jpg");
		Detection detection = new FranceIdentityDetection(file) ;
		detection.execution() ;
		assertFalse(detection.getResult());
	}
	
	@Test
	public void testCNIphotoCouleur() {
		File file = new File("document/image/CNI-photoCouleur.png");
		Detection detection = new FranceIdentityDetection(file) ;
		detection.execution() ;
		assertFalse(detection.getResult());
	}
}

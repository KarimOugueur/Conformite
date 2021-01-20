package com.guillouches.application.boot;

import java.io.File;

import com.guillouches.application.FranceIdentityDetection;


public class Boot {

	public static void main(String[] args) throws Exception {

		FranceIdentityDetection fid1 = new FranceIdentityDetection(new File("./uploads/idc1.jpg"));
		
		fid1.execution();
		
		System.out.println("idc1: " + fid1.getResult());
	
	}

}

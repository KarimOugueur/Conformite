package com.guillouches.application.boot;

import java.io.File;

import com.guilloches.application.FranceIdentityDetection;

public class Boot {

	public static void main(String[] args) throws Exception {

		FranceIdentityDetection fid1 = new FranceIdentityDetection(new File("./uploads/test.jpg"));
		fid1.execution();
		System.out.println("idc1: " + fid1.getResult());

	}

}

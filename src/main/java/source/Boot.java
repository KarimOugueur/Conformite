package source;

import java.io.File;

import source.boot.Rocket;
import source.detection.types.france.FranceIdentityDetection;

public class Boot {
    public static void main(String[] args) throws Exception
	{
        //Rocket.run();
    	FranceIdentityDetection fid1 = new FranceIdentityDetection(new File("./uploads/carte-identite.jpg"));
    	fid1.execution();
    	System.out.println("Corinne Berthier: " + fid1.getResult());
    	FranceIdentityDetection fid2 = new FranceIdentityDetection(new File("./uploads/enzo.jpg"));
    	fid2.execution();
    	System.out.println("Test Enzo: " + fid2.getResult());
    	FranceIdentityDetection fid3 = new FranceIdentityDetection(new File("./uploads/curtis.jpg"));
    	fid3.execution();
    	System.out.println("Test Curtis: " + fid3.getResult());
    	FranceIdentityDetection fid4 = new FranceIdentityDetection(new File("./uploads/carte-identite-5.jpg"));
    	fid4.execution();
    	System.out.println("Test fausse carte: " + fid4.getResult());
    	FranceIdentityDetection fid5 = new FranceIdentityDetection(new File("./uploads/Flo.jpg"));
    	fid5.execution();
    	System.out.println("Test Floriane: " + fid5.getResult());
    }
}

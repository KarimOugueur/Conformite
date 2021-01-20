import java.io.File;

import guilloches.detection.types.france.FranceIdentityDetection;

public class Boot {
	public static void main(String[] args) throws Exception {
		
		FranceIdentityDetection fid1 = new FranceIdentityDetection(new File("./uploads/carte-identite.jpg"));
		fid1.execution();
		System.out.println("resultat: " + fid1.getResult());
		
	}
}

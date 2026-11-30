package lab3b;

public class RegistrationPlateFactory {
	private static String[] regPlate = {
			"LA05 XYZ", // London
			"NG58 JKL", // Nottingham
			"MA13 HYP", // Manchester
			"BX06 TUV", // Birmingham
			"CF67 QRS", // Cardiff
			"YS09 PQR", // Yorkshire
			"WD21 NML", // Exeter 
			"KR16 FGH", // Northampton
			"SJ04 UVW", // Glasgow
			"LV22 ABC", // Liverpool
			"WX19 XYZ", // Bristol
	};
	
	private static int nextIndex = 0;
	
	 static RegistrationPlate getNextRegPlate() {
	
		RegistrationPlate plate = new RegistrationPlate(regPlate[nextIndex]);
		nextIndex++;
		return plate;
	}
}

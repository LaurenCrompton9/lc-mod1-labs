package labs8;

public class Program {

	public static void main(String[] args) {
		Car[] cars = new Car[4];
		cars[0] = new Car("Ford", 3);
		cars[1] = new RacingCar("Subaru", 11, "Sam", 5);
		cars[2] = new Car("Hyundai", 7);
		cars[3] = new RacingCar("Ferrari", 13, "Lauren", 7);
	
		processCars(cars);
}

	private static void processCars(Car[] cars) {
		for(int i = 0; cars.length > i; i++) {
			cars[i].getToSixty();
			cars[i].accelerate(2);
			System.out.println("\n" + cars[i].getDetails());
			 if(cars[i] instanceof RacingCar) {
				 RacingCar rc = (RacingCar) cars[i];
				 System.out.println(" Driver:" + rc.driver + " Turbo Factor: " + rc.turboFactor);
			 }
			 }
		}
	}
	


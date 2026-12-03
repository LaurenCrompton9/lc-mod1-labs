package labs8;

public class RacingCar extends Car {
	String driver;
	int turboFactor;
	
	RacingCar(String model, int speed, String driver, int turboFactor) {
		super(model, speed);
		this.driver = driver;
		this.turboFactor = turboFactor;
	}
	void accelerate(int seconds) {
		super.accelerate(seconds);
		speed = speed * turboFactor;
	}
	
}

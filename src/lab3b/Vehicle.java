package lab3b;

public class Vehicle {
	
	int speed;
	int lane;
	int distanceTravelled;
	RegistrationPlate registrationPlate;
	
	public Vehicle() {
	 this.registrationPlate = RegistrationPlateFactory.getNextRegPlate();

	}
	
	public void setSpeedAndLane(int s, int l) {
		this.speed = s;
		this.lane = l;
	}
	
	void accelerate(int amount) {
		speed += amount;
		if(speed > 200) {
			speed = 200;
		}
		distanceTravelled += amount;
	}
	
	void brake(int amount) {
		 speed -= amount;
		 if (speed < 0 ) {
			 speed = 0;
		 }
	}
	
	String getDetails() {
		return "Speed: " + speed + " Lane: " + lane + " distanceTravelled: " + distanceTravelled + " Plate number: " + registrationPlate.getNumber();
	}
}

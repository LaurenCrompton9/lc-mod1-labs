package labs8;

public class Car {
	String model;
	int speed;
	
	Car(String model, int speed){
		this.model = model;
		this.speed = speed;
	}
	
	void setModel(String model) {
		this.model = model;
	}
	String getModel() {
		return model;
	}
	
	void setSpeed(int speed){
		this.speed = speed;
	}
	
	int getSpeed() {
		return speed;
	}
	
	void getToSixty(){
		speed = 60;
	}
	
	void accelerate(int seconds){
		speed = speed + (5 * seconds);
	}
	
	String getDetails() {
		return "Model: " + model +
				" Speed: " + speed;
	}

	
}

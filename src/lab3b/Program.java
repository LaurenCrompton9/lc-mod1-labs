package lab3b;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		ArrayList<Vehicle> vehicles = new ArrayList<>();
		
		vehicles.add(new Vehicle());
		vehicles.add(new Vehicle());
		vehicles.add(new Vehicle());
		
		for (Vehicle vehicle : vehicles) {
			System.out.println(vehicle.getDetails());
		}

	}

}

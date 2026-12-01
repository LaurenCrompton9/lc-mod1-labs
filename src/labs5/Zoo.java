package labs5;

import java.util.HashMap;

public class Zoo {
	
	HashMap<String, Integer> animalMap = null;
	String[] originalAnimals = {"Zebra", "Lion", "Buffalo"};
	String[] newAnimals = {"Zebra", "Gazelle", "Buffalo", "Zebra"};
	
	public Zoo() {
		animalMap = new HashMap<>();
		addAnimals(originalAnimals);
		addAnimals(newAnimals);
		displayAnimalData();
	}
	
	void addAnimals(String[] animals) {
		for(int i = 0; i < animals.length; i++) {
			if(animalMap.containsKey(animals[i])) {
				int count = animalMap.get(animals[i]); // get returns the value of the key provided. Our values are an integer
				animalMap.put(animals[i], count + 1);
			}else {
			animalMap.put(animals[i], 1);
			
			}
		}
	}
	void displayAnimalData() {
		for(String animal1 : animalMap.keySet() ) {
		
			System.out.println(animal1 + " " + animalMap.get(animal1));
		}
	}
}

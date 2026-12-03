package labs9;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		Animal[] animals = new Animal[3];
		animals[0] = new Fish("Salmon");
		animals[1] = new Duck("Mallard");
		animals[2] = new Penguin("Emperor");
		
		for(int i = 0; animals.length > i; i++) {
			System.out.println(animals[i].name);
		}

	}

}

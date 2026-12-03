package labs9;

public  class Fish extends Animal {

	Fish(String name) {
		super(name);
		this.animalType = animalType.Fish;
		// TODO Auto-generated constructor stub
	}
	
	public void swim() {
		System.out.print("Swimming fish");
	}

}

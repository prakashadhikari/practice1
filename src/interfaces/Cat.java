package interfaces;

public class Cat implements Animal {
	@Override
	public void eat() {
		System.out.println("Eating veg");
		
	}

	@Override
	public void sleep() {
		System.out.println("sleeping in house");
		
	}

}

package interfaces;

public class Lion implements Animal {

	@Override
	public void eat() {
		System.out.println("Eating non veg");
		
	}

	@Override
	public void sleep() {
		System.out.println("sleeping in dens");
		
	}
	

}

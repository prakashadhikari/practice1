package polymorphism;

public class MethodOverridingTest {

	public static void main(String[] args) {
		Animal animal = new Animal();
		animal.run();
		
		animal= new Dog();
		animal.run();
		animal.jump();

	}

}

package abstractt;

public abstract class Animal {
	//non abstract method
	void run(){
		System.out.println("Running 10 miles.hr");
	}

	//abstract method (definition/implementation is not known)
	abstract void makeSound();
}

class Dog extends Animal{

	@Override
	void makeSound() {
		System.out.println("Its barking");
		
	}
	
	
}

class Cat extends Animal{

	@Override
	void makeSound() {
		System.out.println(".....meu.....");
		
	}
}
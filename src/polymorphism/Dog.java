package polymorphism;
//inheritence contains IS-A relationship

//method Overriding>>modifying existing method of Parent class

public class Dog extends Animal {
	// specific method of Dog class
	void bark() {

		System.out.println("barking");
	}

	// method Overriding>>modifying existing method of Parent class

	void run() {

		System.out.println("running at 200miles/hr");
	}

}
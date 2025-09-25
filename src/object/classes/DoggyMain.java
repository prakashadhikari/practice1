package object.classes;

public class DoggyMain {

	public static void main(String[] args) {
		//object created using default constructor
		Doggy doggy1=new Doggy();

		System.out.println(doggy1.name);
		System.out.println(doggy1.age);
		System.out.println(doggy1.color);
		
		
		//parameteric constructor
		Doggy doggy2=new Doggy("Sweety",6,"black");
	System.out.println(doggy2.name+ " " + doggy2.age+ " "+doggy2.color );
	
	Doggy doggy3=new Doggy("Rocky",5,"brown");
	System.out.println(doggy3.name+ " " + doggy3.age+ " "+doggy3.color );
	}

}

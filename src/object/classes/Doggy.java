package object.classes;

public class Doggy {

	
		//properties
				String name= "Jacky";//null
				int age =10;//0
				String color= "white";//null
				
			
				//behaviour/merhods
				void bark() {
					System.out.println("Dog is barking");
				}
				
		//default constructor
				Doggy(){

	}
				//parameterized constructor
				Doggy(String name, int age, String color){
					this.name=name;
					this.age=age;
					this.color=color;
				}


}
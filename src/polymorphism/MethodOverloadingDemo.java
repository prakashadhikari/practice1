package polymorphism;

//polymorphism-- one name but many form
//types: compile time polymorphism(method overloading) and run time polymorphism(method overriding)
//method overloading: It always happens within same class, same method name with different paramerter
//method overriding:

public class MethodOverloadingDemo {
	
	void add(int no1, int no2) {
		System.out.println(no1+no2);
		}
	
	void add(int no1, int no2, int no3) {
		System.out.println(no1+no2+no3);
		}
	
	
	void add(String no1, String no2, String no3) {
		System.out.println(no1+no2+no3);
		}
	
	
	
	
	
	
	

	public static void main(String[] args) {
		MethodOverloadingDemo test = new MethodOverloadingDemo();
		test.add(1, 2);

	}

}

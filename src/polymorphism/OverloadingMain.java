package polymorphism;
//Run time polymorphism(overriding) always happens across the class(inheritance must be involved)
//
public class OverloadingMain {

	public static void main(String[] args) {
		
		MethodOverloadingDemo test = new MethodOverloadingDemo();
		test.add(1, 2);
		test.add(10, 20, 30);
		test.add("10", "20", "30");

	}

}

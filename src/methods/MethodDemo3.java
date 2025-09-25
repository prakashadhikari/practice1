package methods;

public class MethodDemo3 {

	
	public static void main(String[] args) {
		sum(20, 40);
		multiply(3 ,2, 7);
		printHello();

	}

	static void sum(int x, int y) {// user defined method
		int result = x + y;
		System.out.println(result);

		multiply(5, 4);
	}

	static void multiply(int x, int y) {// user defined method
		int result = x * y;
		System.out.println(result);

}
	//method overloading
	static void multiply(int x, int y, int z) {// user defined method
		int result = x * y * z;
		System.out.println(result);
	}
	
	static void printHello() {// user defined method no parameter
	
		System.out.println("Print Hello");}
	
}
package methods;

public class MethodDemo2 {

	public static void main(String[] args) {
		sum(20, 40);
		multiply(3, 7);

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

}

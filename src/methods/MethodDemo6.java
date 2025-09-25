package methods;

public class MethodDemo6 {

	public static void main(String[] args) {
		int sum=MethodDemo5.sum(40,50);
		System.out.println(sum);

		//calling non static method
		MethodDemo5 obj = new MethodDemo5();
		boolean isEven=obj.checkEven(sum);
		//boolean isEven=checkEven(collectedSum);
		System.out.println(isEven);
	}

}

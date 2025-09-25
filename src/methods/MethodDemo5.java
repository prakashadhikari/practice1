package methods;

public class MethodDemo5 {

	public static void main(String[] args) {
		int collectedSum= sum (21, 40);
		System.out.println(collectedSum);
		
		
		MethodDemo5 obj = new MethodDemo5();
		boolean isEven=obj.checkEven(collectedSum);
		//boolean isEven=checkEven(collectedSum);
		System.out.println(isEven);

	
	}
	
		static int sum(int x, int y) {// user defined method
			int result = x + y;
			return result;
			

		

	}
		
		 boolean checkEven(int no) {

			if (no % 2 == 0) {
				return true;
			} else {
				return false;
			}

	}

}

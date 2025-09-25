package methods;

public class MethodDemo7 {

	public static void main(String[] args) {
		
		
		
		
		 int[] numbers = { 2, 4, 10, 20, 4 };
		 
		 
		 System.out.println(sumOfArray(numbers));


	}
	static int sumOfArray(int[] nums){
		int sum=0;
		for(int num: nums) {
			sum+=num;
		}
		return sum;
		
	}

}

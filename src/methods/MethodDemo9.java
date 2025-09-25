package methods;

public class MethodDemo9 {

	public static void main(String[] args) {
		int arr[] = new int[] { 1, 3, 4, 5, 6 };
		int result = primeNumber(arr);
		
		if (result!=-1) {
			System.out.println("the first even number is " +result);
		}
		else {
			System.out.println("there is no even number");
		}
		

	}

	static int primeNumber(int[] nums) {

		for (int num : nums) {

			if (num % 2 == 0) {
				return num;
			}

		}
		return -1;
	}
}

package methods;

public class MethodDemo8 {

	public static void main(String[] args) {

		int[] numbers = new int[] { 2, 4, 10, 20, 4 };

		System.out.println(largestNumber(numbers));

		int[] numbers2 = {4, 5, 10, 30, 50 ,20};
		System.out.println(smallestNumber(numbers2));

	}

	static int largestNumber(int[] nums) {

		int largest = nums[0];
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] > largest) {
				largest = nums[i];

			}

		}
		return largest;

	}
	
	static int smallestNumber(int[] nums) {
		int smallest= nums[0];
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] < smallest) {
				smallest = nums[i];
	}
		}
		return smallest;
}
}
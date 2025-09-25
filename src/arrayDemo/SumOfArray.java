package arrayDemo;

public class SumOfArray {

	public static void main(String[] args) {
		int[] arr2 = new int[] { 2, 4, 10, 20, 4 };
		int sum = 0;
		for (int num : arr2) {
			sum = sum + num;

		}
		System.out.println(sum);

	}

}

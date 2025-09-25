package arrayDemo;

public class EvenNumbers {

	public static void main(String[] args) {
		int arr[] = new int[] { 1, 2, 3, 4, 5, 6 };

		for (int num : arr) {

			if (num % 2 == 0) {
				System.out.println(num);

			}

		}
	}
}

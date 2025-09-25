package arrayDemo;

public class ArrayDemo {

	public static void main(String[] args) {

		// way1
		int[] arr1 = new int[4];
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;
		arr1[3] = 40;

		// way2
		int[] arr2 = { 1, 2, 3, 4 };

		// print all elements of array using for loop

		for (int i = 0; i <= arr2.length; i++) {
			System.out.println(arr1[i]);

		}
		System.out.println("print the elemnsts of array2 using for loop");

		for (int i = 0; i < arr2.length - 1; i++) {
			System.out.println(arr2[i]);

		}
		for (int i = 0; i < arr2.length-1; i++) {
			System.out.println(arr2[i]);

		}
	}
}

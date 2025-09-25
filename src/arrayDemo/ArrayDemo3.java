package arrayDemo;

public class ArrayDemo3 {

	public static void main(String[] args) {

		int[] arr1 = new int[4];
		arr1[0] = 10;
		arr1[1] = 20;
		arr1[2] = 30;
		arr1[3] = 40;
		int[] arr2 = { 1, 2, 3, 4 };

		// print all elements of array using for loop

		for (int num : arr2) {
			System.out.println(num);
		}
			
			for (int num : arr1) {
				System.out.println(num);

		}
			
			System.out.println(" print double of all elemsnts of arr2 using for each loop");
			
			for (int num : arr2) {
				System.out.println(num*2);

		}

	}

}

package arrayDemo;

public class MaxNumber {

	public static void main(String[] args) {
		int[] arr3 = new int[] { 2, 4, 10, 20, 4 };
		int max = 2;
		for (int num : arr3) {
			if (num > max) {
				max = num;

			}

		}

		System.out.println(max);
		
		int arr[]= {1,5,4,10,20,30};
		int largest= arr[0];
		for(int i=1; i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
		}
		System.out.println("largest number is "+ largest);
		
	}

}

package methods;

public class copyArrayWithMethod {

	public static void main(String[] args) {
		// original array
		int orginalArray[] = { 10, 12, 13, 15, 16, 17 };
		// displaying original array
		System.out.println("This is original array : ");
		for (int num : orginalArray) {
			System.out.print(num + " ");
		}

		//calling method
		int[] copiedArray= copyArray(orginalArray);
		
		// displaying copied array
		System.out.println("");
		System.out.println("This is copied array from oringinal : ");
		for (int num1 : copiedArray) {
			System.out.print(num1 + " ");
		}

	}

	// copying array using method
	static int[] copyArray(int[] orginalArray) {
		int[] copiedArray = new int[orginalArray.length];
		for (int i = 0; i < orginalArray.length; i++) {
			copiedArray[i] = orginalArray[i];
		}
		return copiedArray;

	}

}

package arrayDemo;
import java.util.Scanner;
public class FindIndex {

	public static void main(String[] args) {
		 int[] arr = {10, 20, 30, 40, 50};

	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter the element to find: ");
	        int target = scanner.nextInt();

	        int index = -1; // default if not found

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == target) {
	                index = i;
	                break; // stop at first occurrence
	            }
	        }

	        if (index != -1) {
	            System.out.println("Element found at index: " + index);
	        } else {
	            System.out.println("Element not found in array.");
	        }

	      scanner.close();
	    }
	
		

	

}

package arrayDemo;

public class ReverseNum {

		
		    public static void main(String[] args) {
		        int[] numbers = {5, 10, 15, 20, 25, 26,2};

		        System.out.println("Original array:");
		        printArray(numbers);

		        // Reverse the array using a for loop
		        int n = numbers.length;
		        for (int i = 0; i < n / 2; i++) {
		            int temp = numbers[i];
		            numbers[i] = numbers[n - 1 - i];
		            numbers[n - 1 - i] = temp;
		        }

		        System.out.println("Reversed array:");
		        printArray(numbers);
		    }

		    // Method to print the array
		    public static void printArray(int[] array) {
		        for (int num : array) {
		            System.out.print(num + " ");
		        }
		        System.out.println();
		    }
		

	}


 
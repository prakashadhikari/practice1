package arrayDemo;
import java.util.Scanner;
public class SpecificNumber {

	public static void main(String[] args) {
        int[] arr = {5, 10, 15, 20, 25};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to check: ");
        int target = scanner.nextInt();

        boolean found = false;

        for (int num : arr) {
            if (num == target) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Array contains the value " + target);
        } else {
            System.out.println("Array does NOT contain the value " + target);
        }

        scanner.close();
    }


	

}

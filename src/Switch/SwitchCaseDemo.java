package Switch;
import java.util.Scanner;
public class SwitchCaseDemo {

	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
        System.out.println("Enter option (1-3): ");
        int option = sc.nextInt();
        
        switch (option) {
            case 1:
                System.out.println("You selected Option 1: View");
                break;
            case 2:
                System.out.println("You selected Option 2: Edit");
                break;
            case 3:
                System.out.println("You selected Option 3: Delete");
                break;
            default:
                System.out.println("Invalid option");

	}

}
}
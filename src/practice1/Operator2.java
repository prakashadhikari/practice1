package practice1;

public class Operator2 {

	public static void main(String[] args) {
		int a = 10, b = 20;
		

		// AND operator
        if (a < b && b < 30) {
            System.out.println("Both conditions are true");
        }

        // OR operator
        if (a > b || b == 20) {
            System.out.println("At least one condition is true");
        }

        // NOT operator
        boolean result = !(a == b);
        System.out.println("Negation result: " + result);
        
        
   
	}

}

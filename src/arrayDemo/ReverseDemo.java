package arrayDemo;

public class ReverseDemo {

	public static void main(String[] args) {
		
		    
		        int number = 123456;
		        int reversedNumber = 0;
				/*
				 * while (number != 0) { int digit = number % 10; reversedNumber =
				 * reversedNumber * 10 + digit; number /= 10; }
				 */
		       for(int i=0;i<6;i++) {;
		        if (number != 0) {
		            int digit = number % 10;
		            reversedNumber = reversedNumber * 10 + digit;
		            number /= 10;
		        }
		       
		       
		    }
		       System.out.println("Reversed number: " + reversedNumber); // Output: 4321
		}

}



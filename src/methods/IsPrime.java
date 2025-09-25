package methods;

import java.util.Scanner;

public class IsPrime {
	   public static void main(String[] args) {
	        
	        Scanner sc = new Scanner(System.in);
	        System.out.println("Enter the number");
	        int number = sc.nextInt();

	        if (prime(number)) {
	            System.out.println(number + " is a prime number.");
	        } else {
	            System.out.println(number + " is not a prime number.");
	        }
	        sc.close();
	    }

		    // Method to check if a number is prime
		    static boolean prime(int num) {
		        if (num <= 1) {
		            return false; // 0 and 1 are not prime
		        }

		        for (int i = 2; i <= Math.sqrt(num); i++) {
		            if (num % i == 0) {
		                return false; // Not a prime number
		            }
		        }

		        return true; // Prime number
		        
		    }

		    
		
	}
	



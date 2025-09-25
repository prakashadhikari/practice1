package loops;

public class LoopTask {

	public static void main(String[] args) {
		
		//finding the factorial of 5
		/* int num = 5;
	        int factorial = 1;

	        for (int i = 1; i <= 5; i++) {
	            factorial *= i;
	        }

	        System.out.println("Factorial of " + num + " is " + factorial);*/
		
	      //finding the factorial of 5
		      int factorial =1;

		        for (int i = 1; i <= 5; i++) {
		           // factorial *= i;
		            factorial=factorial*i;
		        }

		        System.out.println("Factorial of " + 5 + " is " + factorial);
	        
	        
		//printing even number using for loop
			
				for(int i=2; i<=20; i=i+2) {
					
					System.out.println(i);
					}

	}

}

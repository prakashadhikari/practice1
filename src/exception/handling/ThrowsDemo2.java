package exception.handling;

import java.util.Scanner;

public class ThrowsDemo2 {

	public static void main(String[] args)  {
		
		int divide = 0;
		try {
			divide = takeInput();
		}
		catch(Exception e){
			//e.printStackTrace();
			System.out.println(e.getMessage());
			return;
		}
		
		System.out.println("the division two number is:" +  divide);
		System.out.println("Thank you");
		

	}
	
	
	static int takeInput() throws Exception{
		
		System.out.println("Enter first number");
		Scanner sc= new Scanner(System.in);
		int no1 = sc.nextInt();
		System.out.println("Enter second number");
		int no2 = sc.nextInt();
		
		sc.close();
		if(no2==0) {
			Exception exception =new Exception("anything divided by 0 is infinity");
			throw exception;
				
		}
		int divide = no1/no2;
		
		return divide;
		
	}
	
	

}

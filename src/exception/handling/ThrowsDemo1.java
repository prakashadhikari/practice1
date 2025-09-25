package exception.handling;

import java.util.Scanner;

public class ThrowsDemo1 {
	
	public static void main(String[] args) {
		
		String name = null;
		try {
		name = takeInput();
		}
		catch(Exception e){
			e.printStackTrace();
			return;
		}
		System.out.println("Hello "+ name);
		System.out.println("Thank you");
		

	}
	
	
	static String takeInput() throws Exception{
		
		System.out.println("Enter your name");
		Scanner sc= new Scanner(System.in);
		String name = sc.nextLine();
		
		if(name.equals("agile")) {
			Exception exception =new Exception("agile name is not permitted");
			throw exception;
			
		}
		return name;
		
		
		
		
		
	}

}

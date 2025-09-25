package exception.handling;

public class exceptionDemo1 {
// when exception comes the program abnormally terminated and doesnt continue further
	public static void main(String[] args) {
		
		int no1 = 100;
		int no2=0;
		//int no3 = 0;
		
		System.out.println(no1/2);
		
		//exception handling
		try {
			
		System.out.println(no1/no2);//exception thrown (arithmetic exception)
		}
		catch(Exception ex){
			System.out.println("Error, cannot divide by 0");
			
		}
		
		
		System.out.println("End of the program");
		
		
		
		
		
		
		

	}

}

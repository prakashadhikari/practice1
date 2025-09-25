package exception.handling;

public class ExceptionDemo3 {
//corresponding to one try block, we can use many catch block
	public static void main(String[] args) {
		
		try {
			int no1 = 100;
			int no2=0;
			//int no3 = 0;
			
			System.out.println(no1/2);//50
			
				
			System.out.println(no1/no2);//exception thrown (arithmetic exception)
				System.out.println("this line creates issue");
			
			}
		catch(NullPointerException ex){//exception is arithmetic so it is skipped
			System.out.println("Null pointer exception");
		}
		
		catch(ArithmeticException ex){//only this will work because the exception is arithmetic
			System.out.println("Arthmetic exception");
		}
			
			catch(Exception ex){//exception is already catched in previous block
				System.out.println("Error, cannot divide by 0");
				
			}
			
				System.out.println("program continues");
			

	}

}

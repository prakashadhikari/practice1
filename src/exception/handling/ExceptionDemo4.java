package exception.handling;

public class ExceptionDemo4 {

	public static void main(String[] args) {
		try {
			int no1 = 100;
			int no2=0;
			//int no3 = 0;
			
			System.out.println(no1/2);//50
			
				
			System.out.println(no1/no2);//exception thrown (arithmetic exception)
				System.out.println("this line creates issue");
			
			}
		
			catch(NullPointerException ex){
				System.out.println("Error, cannot divide by 0");
				
			}
		finally {//the code inside finally always executes, no matter exception handled or not
			
			System.out.println("This block always executers");
		}
		
				System.out.println("program continues");

	}

}

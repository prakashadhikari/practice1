package practice1;

public class IfElseDemo2 {

	public static void main(String[] args) {
		/*int no = 11;
		
		if(no %2 == 0) {
			System.out.println("number is even");
		}
		else {
			System.out.println("It is odd");
		}
*/
		
		int marks=80;
		
		if(marks==20) {
			System.out.println("you are failed");
		}
		
		else if(marks==40) {
			System.out.println("you are passed");
			
		}
		else if(marks==60 && marks<75) {
				System.out.println("first division");
		}
		
		else {
			System.out.print("Honorous");
		}
	}

}

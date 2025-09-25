package strings;

public class StringDemo2 {
//String are immutable, once created it cannot be modified
	public static void main(String[] args) {
		
		String s1= "Prakash";
		s1=s1+"Nepal";
		s1=s1+2025; //after this statements the previous objects are stored in garbage collector
		
		System.out.println("s1 is "+ s1);
		
		

	}

}

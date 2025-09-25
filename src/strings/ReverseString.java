package strings;

public class ReverseString {

	public static void main(String[] args) {
				
		//using for loop
		  String str = "Hello, world"; 
		  String reversed = "";
		  
		  for (int i = str.length()-1; i >= 0; i--){ 
			  
			  reversed += str.charAt(i);
		  }
		  
		  System.out.println("Reversed: " + reversed);
		 
		
		  //second way using inbuilt stringbuilder, reverse and toString methods
		        String str1 = "Prakash";
		        String reversed1 = new StringBuilder(str1).reverse().toString();
		        System.out.println("Reversed: " + reversed1);
		        
		        
		    
		
	}
}
	


package builder.buffer;

public class ReverseString {
	 

	public static void main(String[] args) {
		
		        reverse1();//calling method reverse1
		        reverse2();
		        reverse3();
		    
		
	}
	//using inbuilt stringbuilder, reverse and toString methods
	static void reverse1() {
		String str1 = "Prakash";
        String reversed1 = new StringBuilder(str1).reverse().toString();
        System.out.println("Reversed: " + reversed1);
		
	}
	
	
	//reverse using for loop
	static void reverse2() {
		
	  String str = "Hello, world"; 
	  String reversed = "";
	  
	  for (int i = str.length()-1; i >= 0; i--){ 
		  
		  reversed += str.charAt(i);
	  }
	  
	  System.out.println("Reversed: " + reversed);

}
	//using characterarray and swapping elements
	static void reverse3() {
		
		String str = "Kathmandu";
        char[] chars = str.toCharArray();

        for (int i = 0, j = chars.length - 1; i < j; i++, j--) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }

        System.out.println("Reversed: "+ new String(chars));
	}
}


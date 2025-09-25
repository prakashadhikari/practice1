package strings;

//Strings is a class in java. all strinbg created are object of this class.
//when we do any operation with string and any datatypes then the final result is string. 
public class StringDemo1 {

	public static void main(String[] args) {
		//creating strings--way1
		String strl = "Prakash";//most frequently used.
		
		
		  //creating string--way2 (using new keyword) String str2 = new
		  String str2=new String("Prakash");
		  
		  String str3=2+3+"Prakash"; System.out.println(str3);
		  System.out.println(2+3+"Prakash"+2);//5Prakash2
		  
		  System.out.println(2+3+"Prakash"+2+3);//5Prakash23
		  
		  System.out.println("2"+3+"Prakash"+2+3);//23Prakash23
		 
		System.out.println(strl.length());
		
		System.out.println(strl.charAt(0));//print 1st character
		
		System.out.println(strl.charAt(strl.length()-1));//printing last character
		
		//using sub string
		System.out.println("Substring===");
		System.out.println(strl.substring(1));//rakash
		System.out.println(strl.substring(2));//akash
		
		System.out.println("substring==version2");
		System.out.println(strl.substring(0,4));//Prak
		
		System.out.println(strl.substring(0,7));//prakash
		
		System.out.println(strl.substring(2,5));//aka
		
		System.out.println("JavaSpringHibernate".substring(0,4));//java
		System.out.println("JavaSpringHibernate".substring(10,"JavaSpringHibernate".length()));//hibernate
		
		
		

	}

}

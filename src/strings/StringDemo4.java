package strings;

public class StringDemo4 {

	public static void main(String[] args) {
		
		String s1= "spring";//internpool/stringpool area
		String s2= "spring";//internpool object doesnt allow duplicate values
		String s3= new String("spring");//heap memory, allow duplicates
		
		//equals() method for string compares content of string objects
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
	}

}

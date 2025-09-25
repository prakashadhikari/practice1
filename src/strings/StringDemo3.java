package strings;

public class StringDemo3 {

	public static void main(String[] args) {
		
		String s1 = "spring java hibernte";
		String s3 = "monkey";
		String s4= "dog";
		String[] arrOfString = s1.split(" ");
		
		for(String str : arrOfString) {
			System.out.println(str);
		}

		String s2 = "spring@java@hibernte";
		String[] arrOfString2 = s1.split("@");
		
		for(String str : arrOfString) {
			System.out.println(str);
	}
		
		//boolean for search
		System.out.println(s1.contains("java"));
		System.out.println(s1.contains("deepa"));
		boolean found= s1.contains("spring");
		System.out.println(found);//true

		//comparing strings alphabetically
		System.out.println(s3.compareTo(s4));//positive no
		System.out.println(s4.compareTo(s3));//negative
		System.out.println(s4.compareTo(s4));
}
}
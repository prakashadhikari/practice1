package builder.buffer;
//equals()method compares address by default if it is not overridden
//stringBuilder/buffer class doesnt override equals methods
public class StringBuilderDemo2 {

	public static void main(String[] args) {
		StringBuilder sb1= new StringBuilder("Hello");
		StringBuilder sb2= new StringBuilder("Hello");
		//convert stringbuilder to string
		String str = sb1.toString();

		//compare contents of two different stringBuider objects
		sb1.equals(sb2);
		System.out.println(sb1.equals(sb2));//false because it compares address
		
		System.out.println(sb1.toString().equals(sb2.toString()));
	}

}

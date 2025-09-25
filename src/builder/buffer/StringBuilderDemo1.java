package builder.buffer;

public class StringBuilderDemo1 {

	public static void main(String[] args) {
		
		StringBuilder sb1 = new StringBuilder("Hello ");
		sb1.append("World");// hello world
		System.out.println(sb1);
		
		sb1.delete(0, 3);//lo worls
		System.out.println(sb1);
		
		sb1.insert(0, "nepal");//nepallo world
		System.out.println(sb1);
		
		sb1.delete(5,7);
		System.out.println(sb1);//nepal world
		
		sb1.reverse(); //dlrow lapen
		System.out.println(sb1);
		
		//method chaining
		
		StringBuilder sb2 = new StringBuilder("Hello ");
		sb2.append("World").delete(0, 3).insert(0, "nepal").delete(5,7).reverse();
		System.out.println(sb2);
	}

}

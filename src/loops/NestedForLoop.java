package loops;

public class NestedForLoop {

	public static void main(String[] args) {

		System.out.println("print multiplication table from 5 to 10 ");
		for(int i=5; i<=10; i++) {
			for(int j=1; j<=10; j++) {
			System.out.println(i*j + " is the product of " + i + " and "  +j);
			}
		}

	}

}

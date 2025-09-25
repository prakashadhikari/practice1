package practice1;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" enter the number");
		int num1 = sc.nextInt();
		
		
		if(num1%2==0) {
		System.out.println("the number is even");
		}
		else {
			System.out.println("The number is odd");
		}
 sc.close();
	}

}

package practice1;

import java.util.Scanner;

public class LargestNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println(" Enter first Number");
		int num1 = sc.nextInt();

		System.out.println(" Enter second Number");
		int num2 = sc.nextInt();
		
		if(num1>num2) {
			System.out.println("the largest number is" + num1);
		}
		else if (num2>num1){
			System.out.println("the largest number is " + num2);
		}
		else {
				System.out.println("Both are equal");
		}
		sc.close();
	}

}

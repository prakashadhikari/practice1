package practice1;

import java.util.Scanner;

public class LeapYearChecking {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter the Year");
		int year = sc.nextInt();
		
		if(year %400==0 || year%4==0 && year%100!=0) {
			System.out.println(year +"  is a leap Year");
		}
		else {
			System.out.println(year + " is not a leap year");
		}
	}

}

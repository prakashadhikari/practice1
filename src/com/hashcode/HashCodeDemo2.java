package com.hashcode;

public class HashCodeDemo2 {

	public static void main(String[] args) {
		
		Dog dog1= new Dog();
		Dog dog2 = new Dog();
		
		System.out.println(dog1.hashCode());
		System.out.println(dog2.hashCode());
		
		System.out.println(dog1.equals(dog2));//false (by default equal method compare address)
	}

}

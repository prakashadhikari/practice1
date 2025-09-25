package com.hashcode;

public class HashCodeDemo1 {

	public static void main(String[] args) {
		String s1= new String ("Donald");
		System.out.println(s1.hashCode());
		System.out.println(s1.hashCode());
		System.out.println(s1.hashCode());
		
		
		String s2= new String ("Donald");
		System.out.println(s2.hashCode());//same hashcode as they overiding the equal() and hashcode() in  string class so they compare the content.
		
		
		System.out.println(s1.equals(s2));//true
		
		String s3= "Donald";
		System.out.println(s3.hashCode());
	}

}

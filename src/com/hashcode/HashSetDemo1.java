package com.hashcode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
//unordered & unique elements
public class HashSetDemo1 {

	public static void main(String[] args) {
		Set<Integer> hset1=new HashSet();//blank
		System.out.println(hset1);
		hset1.add(10);
		hset1.add(20);
		hset1.add(30);
		hset1.add(10);
		System.out.println(hset1);
		
		Set<String> hset2=new HashSet();//blank
		hset2.add("Mango");
		hset2.add("Apple");
		hset2.add("Orange");
		hset2.add("Banana");
		hset2.add("Mango");
		System.out.println(hset2);
		
		//

	}

}

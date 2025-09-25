package hash.set;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetDemo1 {

	public static void main(String[] args) {
		Dog d1= new Dog ("tommy", 11, 700);
		Dog d2= new Dog ("jacky", 7, 600);
		Dog d3= new Dog ("rocky", 6, 900);
		Dog d4= new Dog ("tommy", 11, 700);

		//HashSet<Dog> hset1 = new HashSet<>();
		Set<Dog> hset1 = new LinkedHashSet();
		hset1.add(d1);
		hset1.add(d2);
		hset1.add(d3);
		hset1.add(d4);
		
		System.out.println(hset1);
		//3 dogs if equal is overridden otherwise 4 dogs.
		
		//search
		System.out.println(hset1.contains(new Dog("tommy", 11, 700))); //true
	}

	}



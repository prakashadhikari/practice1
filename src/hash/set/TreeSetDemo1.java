package hash.set;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo1 {


	public static void main(String[] args) {
		

		Set <Integer>Tset1 = new TreeSet<Integer>();
		Tset1.add(10);
		Tset1.add(20);
		Tset1.add(30);
		Tset1.add(15);
		
		System.out.println(Tset1);
		
		Set <String>Tset2=new TreeSet<>();
		Tset2.add("deepa");
		Tset2.add("sohan");
		System.out.println(Tset2);
	}

}

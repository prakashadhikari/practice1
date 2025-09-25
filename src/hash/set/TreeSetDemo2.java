package hash.set;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo2 {

	public static void main(String[] args) {
		Set<Integer> Tset1 = new HashSet<>();
		Tset1.add(10);
		Tset1.add(20);
		Tset1.add(30);
		Tset1.add(15);
		
		System.out.println(Tset1);
		
		Set<Integer> Tset2 = new TreeSet<>(Tset1);
		System.out.println(Tset2);
		

	}

}

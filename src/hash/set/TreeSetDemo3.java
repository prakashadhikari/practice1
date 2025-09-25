package hash.set;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo3 {

	public static void main(String[] args) {
		Set<Integer> Tset1 = new TreeSet<>();
		Tset1.add(10);
		Tset1.add(20);
		Tset1.add(30);
		Tset1.add(15);
		
System.out.println(Tset1);
		
		Set<Integer> sortDescending = new TreeSet<>(new SortDescendingComparator());
		sortDescending.addAll(Tset1);
		
		System.out.println(sortDescending);
		
	}

}

package hash.set;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetDemo4 {

	public static void main(String[] args) {
		Set <String>Tset2=new TreeSet<>(new sortLengthComparator());
		Tset2.add("deepa");
		Tset2.add("mona");
		Tset2.add("prakash");
		Tset2.add("soojan");
		System.out.println(Tset2);
		

	}

}

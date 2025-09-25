package hash.set;

import java.util.Comparator;

public class SortDescendingComparator implements Comparator<Integer>{

	@Override
	public int compare(Integer o1, Integer o2) {
		
		//return o1.intValue()-o2.intValue();//ascending
		//return o2.intValue()-o1.intValue();//descending
		return o2-o1;//descending
	}

	
	
	

}

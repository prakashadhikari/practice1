package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class TreeHashMapDemo4 {

	public static void main(String[] args) {
	
		//HashMap<Integer, String> hmap1 = new HashMap<>();//empty hashmap
		
		Map<Integer, String> hmap1 = new TreeMap<>();//better
		hmap1.put(101, "prakash");
		hmap1.put(111, "mohan");
		hmap1.put(100, "deepak");
		hmap1.put(50, "aman");
		hmap1.put(50, "mohan");//key cannot duplicate but values can
		
		//System.out.println(hmap1);
		
		//iteration using map.entry
		System.out.println("Iteration using Map.Entry");
		Set<Entry<Integer, String>> setOfEntry =hmap1.entrySet();
		
		for( Entry<Integer, String> entry :setOfEntry) {
			
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
		
		
		System.out.println("using keyset() for iteration over keys");
		for(Integer i : hmap1.keySet()) {
			
			System.out.println(i+ " " + hmap1.get(i));
		}
				
		Map<Integer, String> lmap1 = new TreeMap<>(new SortingDescendingComparator());
		lmap1.put(101, "prakash");
		lmap1.put(111, "mohan");
		lmap1.put(100, "deepak");
		lmap1.put(50, "aman");
		lmap1.put(50, "mohan");	
		System.out.println(lmap1);
				
		
		
		
	}

}

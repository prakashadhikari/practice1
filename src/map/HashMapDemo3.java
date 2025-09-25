package map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo3 {

	public static void main(String[] args) {
	
		//HashMap<Integer, String> hmap1 = new HashMap<>();//empty hashmap
		
		Map<Integer, String> hmap1 = new HashMap<>();//better
		hmap1.put(101, "prakash");
		hmap1.put(111, "mohan");
		hmap1.put(100, "deepak");
		hmap1.put(50, "aman");
		hmap1.put(50, "mohan");//key cannot duplicate but values can
		
		
		System.out.println(hmap1);
		
		Map<String, String> hmap2 = new HashMap<>();//better
		hmap2.put("101", "prakash");
		hmap2.put("111", "mohan");
		hmap2.put("100", "deepak");
		hmap2.put("50", "aman");
		hmap2.put("50", "mohan");//key cannot duplicate but values can
		
		System.out.println(hmap2);
	}

}

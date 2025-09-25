package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapDemo2 {

	public static void main(String[] args) {
	
		//HashMap<Integer, String> hmap1 = new HashMap<>();//empty hashmap
		
		Map<Integer, String> hmap1 = new HashMap<>();//better
		hmap1.put(101, "prakash");
		hmap1.put(111, "mohan");
		hmap1.put(100, "deepak");
		hmap1.put(50, "aman");
		hmap1.put(50, "mohan");//key cannot duplicate but values can
		
		
		System.out.println(hmap1);
		System.out.println(hmap1.get(100));
		
		System.out.println(hmap1.containsKey(500));//false
		System.out.println(hmap1.containsKey(50));//true
		System.out.println(hmap1.containsValue("pravat"));//false
		System.out.println(hmap1.containsValue("aman"));//false
		System.out.println(hmap1.containsValue("prakash"));//true

		System.out.println(hmap1.size());//4
		
		Set<Integer> setOfKeys = hmap1.keySet();	
		System.out.println(setOfKeys);
		
			
		System.out.println(hmap1.values());//all values
	}

}

package map;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class CountingNumberInArray {

	public static void main(String[] args) {
		int[] nums = {1, 2, 2, 3, 1, 4, 2};
		
		 Map<Integer, Integer> countMap = new HashMap<>();

	        for (int num : nums) {
	            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
	        }
	        //result
	        System.out.println(countMap);
	        // Print results
	        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
	            System.out.println(entry.getKey() + " occurs " + entry.getValue() + " times");
	        }
	    }
	
	}



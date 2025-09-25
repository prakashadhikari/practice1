package map;

import java.util.HashSet;
import java.util.Set;

public class CheckDuplicateInArray {

	public static void main(String[] args) {
		
		int[] arr = {2,4,7,6,5};
		
		Set<Integer> hset =new HashSet<>();
		boolean duplicate = false;
		for(  int no  :arr) {
			
			boolean isAdded = hset.add(no);
			if(isAdded == false) {
				System.out.println(" array contains duplicate");
				break;
			}
			
		}
		
		System.out.println(hset);
		

	}

}

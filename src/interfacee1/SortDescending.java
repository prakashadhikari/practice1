package interfacee1;

import java.util.Arrays;
import java.util.Collections;

public class SortDescending implements Sorting {

	@Override
	public void sort(int[] array) {
		System.out.println("This is descending order");
		
		
		// Convert to descending order manually
       int[] descending = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            descending[i] = array[array.length - 1 - i];
        }
        System.out.println("Descending Order: " + Arrays.toString(descending));
		
	}
	
	

}

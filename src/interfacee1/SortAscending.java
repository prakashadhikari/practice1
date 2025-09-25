package interfacee1;

import java.util.Arrays;
import java.util.Collections;


public class SortAscending implements Sorting {

	@Override
	public void sort(int[] array) {
		
		/*
		 * for(int i=1; i<array.length; i++) { for(int j=1;j<array.length;j++) {
		 * 
		 * if (array[j]>array[i]){ array[j]=array[i];
		 * 
		 * } } }
		 */
		
		System.out.println("This is array in ascending orders");
		Arrays.sort(array);
        System.out.println("Ascending Order: " + Arrays.toString(array));
        
        
		
		
	}

	

}

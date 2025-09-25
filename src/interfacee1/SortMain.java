package interfacee1;

import java.util.Collections;
public class SortMain {

	public static void main(String[] args) {
		
		int [] array = {6, 2, 10, 8, 4};
		
		Sorting test = new SortAscending(); 
		test.sort(array);
		
		Sorting test1 = new SortDescending();
		test1.sort(array);

	}

}

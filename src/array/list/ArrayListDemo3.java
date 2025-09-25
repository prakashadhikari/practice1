package array.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		
		List<Integer> alist1=new ArrayList<>(); 		
		alist1.add(200);
		alist1.add(300);
		alist1.add(100);
		alist1.add(50);
		System.out.println(alist1);//[200, 300, 100, 50]
		System.out.println(alist1.get(0));//200
		System.out.println(alist1.get(3));//50
		System.out.println(alist1.size());//4
		
		alist1.remove(3);
		System.out.println(alist1);//[200, 300, 100]
		//serching
		System.out.println(alist1.contains(100));//true
		System.out.println(alist1.contains(50));//false
		//sort
		Collections.sort(alist1);
		System.out.println(alist1);//[100, 200, 300]
		
	}

}

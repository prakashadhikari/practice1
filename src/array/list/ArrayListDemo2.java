package array.list;

import java.util.ArrayList;
import java.util.List;
// <> is known as generics used for type safety
public class ArrayListDemo2 {

	public static void main(String[] args) {
		
		//ArrayList<Integer> alist1=new ArrayList<>();//will store only integers>>way1
		
		List<Integer> alist1=new ArrayList<>(); //way2..better
		//alist1.add("deepa");
		//alist1.add("sohan");
		alist1.add(200);//error as array list now will allow only Strings
		alist1.add(300);
		alist1.add(100);
		System.out.println(alist1);
	}
}
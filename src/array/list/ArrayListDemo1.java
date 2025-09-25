package array.list;

	import java.util.ArrayList;
	// <> is known as generics used for type safty
	public class ArrayListDemo1 {

		public static void main(String[] args) {
			
			ArrayList alist1=new ArrayList();//blank
			System.out.println(alist1);
			alist1.add(10);
			alist1.add(20);
			alist1.add(30);
			alist1.add(15);
			System.out.println(alist1);
			
			ArrayList alist2=new ArrayList();
			alist2.add("deepa");
			alist2.add("sohan");
			alist2.add(200);//not desired
			System.out.println(alist2);
			
			//creating a list which stores only string
			ArrayList<String> alist3=new ArrayList<>();
			alist3.add("deepa");
			alist3.add("sohan");
			//alist3.add(200);//error as array list now will allow only Strings
			System.out.println(alist3);
		}

	}


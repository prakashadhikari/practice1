package array.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo5 {

	public static void main(String[] args) {
			
			Employee emp1 = new Employee("Prakash", 21, 400);
			Employee emp2 = new Employee("Deepa", 20, 500);
			Employee emp3 = new Employee("Hem", 22, 600);
			Employee emp4 = new Employee("Prakash", 21, 400);
			//create arraylist of 3 employees
			
			List<Employee> empList = new ArrayList<>();
			empList.add(emp1);
			empList.add(emp2);
			empList.add(emp3);
			empList.add(emp4);
			
			System.out.println(empList);
			//comparing
			System.out.println(emp1.equals(emp4));//false (when equals() is not overridden).
			
			//sort by salary
			Collections.sort(empList);
			System.out.println("Listing by salary" +empList);
			
			//sort by name
			Collections.sort(empList, new SortingByNameComparator());
			System.out.println(empList);
			
			
			

		}


	}



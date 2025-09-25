package array.list;

import java.util.ArrayList;
import java.util.List;
//equals()==comparing two employees
public class ArrayListDemo4 {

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
		
		System.out.println(emp1.equals(emp4));//false (when equals() is not overridden).
		
		

	}

}

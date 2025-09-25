package object.classes;

public class EmployeeMain {
//using toString()
	public static void main(String[] args) {
		Employee emp1 = new Employee(101,"Prakash",5000);
		Employee emp2 = new Employee("Deepa",102 ,6000);
		Employee emp3 = new Employee(103,"Nabin",7000);
		
		System.out.println(emp1.empId+ " "+ emp1.name+" "+ emp1.salary);
		System.out.println(emp2.empId+ " "+ emp2.name+" "+ emp2.salary);
		System.out.println(emp3.empId+ " "+ emp3.name+" "+ emp3.salary);
		
		//printing whole object in one shot
		System.out.println(emp1); //toString is called automatically
		System.out.println(emp2);
	
		emp1.work();
		emp2.work(" abc");
	
	}
	

}

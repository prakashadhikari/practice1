package object.classes;

public class Employee {
	String name;
	int empId;
	int salary;
	
	
	
	
	//default/no-arument constructor
	public Employee() {
		
	}
//parameterized constructor1
	 public Employee(int empId, String name, int salary) {
		this.name=name;
		this.empId=empId;
		this.salary=salary;
	}
	//parameterized constructor2>> construction overloading
		 public Employee( String name, int empId, int salary) {
			this.name=name;
			this.empId=empId;
			this.salary=salary;
		}
	 //method
	 void work(){
		 System.out.println("The employee is working");
	 }
	 
	 void work(String abc){
		 System.out.println("The employee is working"+ abc);
	 }
	 //overide
	 public String toString() {
		 return "Employee [name="+name+", empId="+ empId +", salary=" +salary+ "]";
	 }
}

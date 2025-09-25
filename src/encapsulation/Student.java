package encapsulation;

public class Student {
	
	private String name ="Prakash";
	private int age=25;
	private String location="Dharan";
	private int id=101;
	private String password="test";
	
	//getters and setters
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {//restriction for negative value or 0
		if(id>0) {
		this.id = id;
	}
		else {
			
			System.out.println("Invalid");
			
		}
	}
	//public String getPassword() {
		//return password;
	//}
	//public void setPassword(String password) {
		//this.password = password;
	//}
	
	

}

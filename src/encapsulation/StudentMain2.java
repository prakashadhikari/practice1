package encapsulation;

public class StudentMain2 {

	public static void main(String[] args) {
		//wants to change id of student
		Student s1 = new Student();
		s1.setId(201);
		System.out.println(s1.getId());
		
		//again wants to change id
		s1.setId(-200);
		System.out.println(s1.getId());
	}

}

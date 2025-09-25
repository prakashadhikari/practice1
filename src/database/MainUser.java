package database;

public class MainUser {

	public static void main(String[] args) {
		
		Dao dao =new Dao();
		//dao.insertRecord(201, "prakash", "prakash@gmail.com");
		
		//dao.deleteRecord(102);//101 is id here
		
		//dao.updateRecord(201, "updated@gmail.com");
		
		//dao.fetchRecord();
		
		//next class
		Dao2 dao2 = new Dao2();
		//dao2.updateRecord(202, "dipak", "dipak@gmail.com");
		//dao2.fetchRecord();
		dao2.deleteRecord("prakash");
	
	}

}
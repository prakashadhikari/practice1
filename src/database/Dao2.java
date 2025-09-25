package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

//executeUpdate() is for insert/delete/update
//executeQuery() is used for select(fetch operation)
public class Dao2 {

	private static final String url = "jdbc:mysql://localhost:3306/demo_db";
	private static final String username = "root";
	private static final String password = "root";

	static Connection getConnection() throws SQLException {

		Connection conn = DriverManager.getConnection(url, username, password);
		return conn;
	}
	
	public void updateRecord(int providedId, String providedName, String providedEmail) {
		try {
			String sql = "update users set name = ?, email = ? where id = ?";
			// get connection
			Connection conn = Dao.getConnection();
			// create a statement
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, providedName);
			ps.setString(2, providedEmail);
			ps.setInt(3, providedId);
			
			int noOfModifiedRows = ps.executeUpdate();
			if (noOfModifiedRows > 0) {
				System.out.println("updated successfully");
			} else {

				System.out.println("some issue with update");
			}

		} catch (Exception e) {
			System.out.println("some exception..details are");
			System.out.println(e.getMessage());
			
			

		}
	}
		
		public void fetchRecord(){
			
			try {
				String sql = "SELECT id, name FROM users where id > ?";
				//get connection
				Connection conn = Dao.getConnection();
				// create a statement
				PreparedStatement ps = conn.prepareStatement(sql);
				ps.setInt(1, 150);
				ResultSet rs = ps.executeQuery();
				while (rs.next()) {
	                int id = rs.getInt("id");
	                String name = rs.getString("name");
	                System.out.println("ID: " + id + ", Name: " + name);
	            }
				
			}
			catch (Exception e) {
				System.out.println("some exception..details are");
				System.out.println(e.getMessage());
			
		}
	}
		
		public void deleteRecord(String name) {
			try {
				String sql = "delete from users where name = ?";
				// get connection
				Connection conn = Dao.getConnection();
				// create a statement
				PreparedStatement ps = conn.prepareStatement(sql);
				ps.setString(1, name);
				int noOfModifiedRows = ps.executeUpdate();
				if (noOfModifiedRows > 0) {
					System.out.println(noOfModifiedRows + " user(s) with name '" + name + "' deleted.");
					//System.out.println("deleted successfully");
				} 
				else {

					System.out.println("some issue with deletion");
				}

			} catch (Exception e) {
				System.out.println("some exception..details are");
				System.out.println(e.getMessage());

			}
		}
	
	}


package advancedjava;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Day1 {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/jdbc";
		String username="root";
		String password="Thamarai@15";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded");
			
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			Statement statement=con.createStatement();
			
			String query="Insert Into employee (`id`,`name`,`email`,`department`,`salary`)"+ "Values(5,'Tinu','tinu@gmail.com','sales',25000)";
			
			int result=statement.executeUpdate(query);
			System.out.println(result);
			
//			display(result);
//			
			
			
			System.out.println(con);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

//	private static void display(ResultSet result) throws SQLException {
//		while(result.next())
//		{
//			int id= result.getInt("id");
//			String name= result.getString("name");
//			String email=result.getString("email");
//			String department=result.getString("department");
//			int salary=result.getInt("salary");
//			
//			System.out.printf("%d %s %s %s %d\n",id,name,email,department,salary);
//		}
//	}

}

//UseCase: Create a table into your db by using java program
package jdbc;
import java.sql.*;
public class UseCase090226 {

	public static void main(String[] args) {
		try {
			//Class.forName("com.mysql.cj.jdbc.Driver"); -> optional
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","Yuvidev@123");
			Statement stmt = con.createStatement();
			String sql = """
					CREATE TABLE IF NOT EXISTS student (
                    roll_no INT PRIMARY KEY,
                    first_name VARCHAR(50),
                    last_name VARCHAR(100),
                    gender CHAR(1),
                    DOB DATE,
                    total_marks INT
                );
				
				""";
			stmt.execute(sql);
			System.out.println("Table created successfully!!!");
			stmt.close();
			con.close();
		}
		catch(Exception e) {
			System.out.println("Database Error " + e.getMessage());
		}

	}

}


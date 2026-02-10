//UseCase: Update Data of the table using java program
package jdbc;
import java.sql.*;

public class UseCase2 {

	public static void main(String[] args) {
		try {
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","Yuvidev@123");
	//Statement st = con.createStatement();
	String sql = """
			update student
			SET total_marks = ?
                WHERE roll_no = ?
			""";
	PreparedStatement ps = con.prepareStatement(sql);
	

      ps.setInt(1, 95);   // new marks  1 → refers to the FIRST ? in the SQL
                                      //95 → the value you want to put there
      ps.setInt(2, 1);    // roll number to update
                           //2 → refers to the SECOND ? in the SQL
                           //1 → the value you want to put there
      ps.setInt(1, 92);
      ps.setInt(2, 2);
    
    int rows = ps.executeUpdate();

        System.out.println("Data updated successfully!!!" + rows);
        
        
        con.close();

		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
//Use Statement when:
//- The SQL query is fixed and does not take any parameters
//- Example: Fetch all students from the table

//Statement stmt = con.createStatement();
//String sql = "SELECT * FROM students";
//ResultSet rs = stmt.executeQuery(sql);

//Use PreparedStatement when:
//- The SQL query has parameters that are set dynamically (user input or variables)
//- It helps prevent SQL injection and improves performance
//- Example: Fetch a student by roll number provided by user

//String sql = "SELECT * FROM students WHERE roll_no = ?";
//PreparedStatement ps = con.prepareStatement(sql);
//ps.setInt(1, userInputRollNo); // Set the parameter value dynamically
//ResultSet rs = ps.executeQuery();

package jdbc;
//To load jdbc package, need to add "requires java.sql;" in module-info.java
import java.sql.*; 
public class JdbcEx {

	public static void main(String[] args) {
		try {
			//Load JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");//Driver's name ->Newer versions auto-load the driver
			/*Class → a predefined Java class
              forName() → a static method of Class
              Class.forName() = “Hey Java, load this class into memory right now”*/
			
			//Create the Connection
			//URL Format -> "jdbc:mysql://hostname:port/database_name","username","password"
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","Yuvidev@123");
			
			//Create Statement
			Statement stmt = con.createStatement();
			
			//Create ResultSet
			ResultSet rs = stmt.executeQuery("select * from employee");
			
			//Process Result
			//rs.next() -> to tell the pointer to move to next row,if there is no row it returns false
			//rs.getInt(), rs.getString() -> to fetch the data
			ResultSetMetaData rsmd = rs.getMetaData();
			/*rs.getMetaData() returns a ResultSetMetaData object that provides information about the 
			  table structure (like column count, names, and types) of the current ResultSet. */
			int columnCount = rsmd.getColumnCount();
			/*`rsmd.getColumnCount()` returns the total number of columns 
			present in the ResultSet (i.e., in the table/query result). */

            while (rs.next()) {
                /*System.out.println(
                    rs.getInt("Employee_ID") + " " +
                    rs.getString("First_Name")
                );  */
            	for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }
                System.out.println();
            } 

		

            //Close connection
            con.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}

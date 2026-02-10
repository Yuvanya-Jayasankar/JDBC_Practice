package jdbc;
import java.sql.*;
//CallableStatement is a JDBC object used to call stored procedures that are already
//saved inside the database.
public class  CallableStatementEx {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db","root","Yuvidev@123" );
          
            CallableStatement cs = con.prepareCall("{CALL getAllEmployees()}");
            //Here, getAllEmployees() -> is a stored procedure

            ResultSet rs = cs.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("emp_id") + " " + rs.getString("name") + " " +rs.getInt("dep_id"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
//Step 1: Load the JDBC driver (optional for recent Java versions)
//Class.forName("com.mysql.cj.jdbc.Driver");

//Step 2: Establish a connection to the database
//Connection con = DriverManager.getConnection(DB_URL, USERNAME, PASSWORD);

//Step 3: Prepare the CallableStatement with stored procedure call syntax
//CallableStatement cs = con.prepareCall("{CALL procedure_name(?, ?)}");

//Step 4: Set input parameters for the stored procedure (index starts at 1)
//cs.setInt(1, value1);
//cs.setString(2, value2);

//Step 5: Execute the CallableStatement
//Use executeQuery() if procedure returns data (SELECT)
//ResultSet rs = cs.executeQuery();
//Or use executeUpdate() if procedure modifies data (INSERT/UPDATE/DELETE)
//int rows = cs.executeUpdate();

//Step 6: Process the ResultSet if available
//while (rs.next()) {
//  // Access data with rs.getInt(), rs.getString(), etc.
//}

//Step 7: Close ResultSet, CallableStatement, and Connection
//rs.close();
//cs.close();
//con.close();

//useCase: Insert data into the table using java program
package jdbc;
import java.sql.*;

public class UseCase1 {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db",
                "root",
                "Yuvidev@123"
            );

            Statement stmt = con.createStatement();

            String sql = """
                   insert into student
                   (roll_no, first_name, last_name, gender, DOB, total_marks)
                   values (1,"Yuvanya","Jayasankar","F","2003-10-29",99),
                   (2,"Shalini","Jayasankar","F","2002-03-01",90),
                   (3,"Surya","Gupta","M","2001-11-09",90);
                """;

            stmt.executeUpdate(sql);
            System.out.println("Data inserted!!!");

            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}


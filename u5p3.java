
import java.sql.*;

class UpdateData {
    public static void main(String args[]) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system", "password");

            Statement stmt = con.createStatement();

            int result = stmt.executeUpdate(
                "UPDATE student SET marks = 95 WHERE rollno = 101");

            System.out.println("Records Updated: " + result);

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

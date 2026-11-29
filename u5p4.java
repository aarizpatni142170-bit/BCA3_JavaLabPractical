
import java.sql.*;

class DeleteStudent {
    public static void main(String args[]) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system", "password");

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM student WHERE rollno=?");

            ps.setInt(1, 101);

            int result = ps.executeUpdate();

            System.out.println("Records Deleted: " + result);

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
    
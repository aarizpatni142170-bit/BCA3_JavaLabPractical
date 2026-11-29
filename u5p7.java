
import java.sql.*;

class UpdateDeleteStudent {
    public static void main(String args[]) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system", "password");

            PreparedStatement ps1 = con.prepareStatement(
                "UPDATE student SET marks=? WHERE rollno=?");

            ps1.setInt(1, 95);
            ps1.setInt(2, 101);

            int update = ps1.executeUpdate();
            System.out.println("Records Updated: " + update);

            PreparedStatement ps2 = con.prepareStatement(
                "DELETE FROM student WHERE rollno=?");

            ps2.setInt(1, 102);

            int delete = ps2.executeUpdate();
            System.out.println("Records Deleted: " + delete);

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}


import java.sql.*;

class InsertStudent {
    public static void main(String args[]) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "system", "password");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO student VALUES(?,?,?)");

            ps.setInt(1, 101);
            ps.setString(2, "Rahul");
            ps.setInt(3, 85);

            int result = ps.executeUpdate();

            System.out.println("Records Inserted: " + result);

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}

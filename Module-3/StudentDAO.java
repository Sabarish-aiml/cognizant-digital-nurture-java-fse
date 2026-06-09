import java.sql.*;

public class StudentDAO {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String password = "root123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            PreparedStatement ps1 = con.prepareStatement("INSERT INTO students VALUES (?, ?)");

            ps1.setInt(1, 4);
            ps1.setString(2, "Rahul");

            int rows = ps1.executeUpdate();
            System.out.println(rows + " record inserted.");

            PreparedStatement ps2 = con.prepareStatement("UPDATE students SET name=? WHERE id=?");

            ps2.setString(1, "Rohan");
            ps2.setInt(2, 4);

            rows = ps2.executeUpdate();
            System.out.println(rows + " record updated.");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

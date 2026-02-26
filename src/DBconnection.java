

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DBconnection {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mlm",
                "root",
                "Ashish@123"
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users  VALUES (?, ?)"
            );

            ps.setInt(1, 4);
            ps.setString(2, "ashu");

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("✅ Success");
            else
                System.out.println("❌ Failed");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

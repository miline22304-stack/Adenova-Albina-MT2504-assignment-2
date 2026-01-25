import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    public static void main(String[] args) {

        String connectionUrl = "jdbc:postgresql://localhost:5432/Dance_Studio";

        try {
            Connection con = DriverManager.getConnection(
                    connectionUrl,
                    "postgres",
                    "120404"
            );

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM dance_subscription");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("client_name") + " | " +
                                rs.getString("dance_style")
                );
            }

        } catch (Exception e) {
            System.out.println("Error while connecting to database");
            e.printStackTrace();
        }
    }
}

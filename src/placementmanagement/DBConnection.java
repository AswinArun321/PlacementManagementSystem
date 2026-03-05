package placementmanagement;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
     public static Connection getConnection() {

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/placement_db?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "Aswin@123"
            );

            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}

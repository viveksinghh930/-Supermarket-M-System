import java.sql.Connection;
import java.sql.DriverManager;

public class JDBC_connector {

    public  static Connection connector(){


        try {
            String url = "jdbc:mysql://localhost:3306/Super_Market";
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection cn = DriverManager.getConnection(url, "root", "root");
         return cn;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
        

        

    }


    
}

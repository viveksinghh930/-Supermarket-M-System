import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Logchack {
    static Scanner sc = new Scanner(System.in);

   public static void check_User(String input, String password) {
        String query;
        if (isInteger(input)) {
            query = "SELECT password FROM Super_Market.Customer WHERE Customar_ID = ?";
            
        } else {
            query = "SELECT password FROM Super_Market.Customer WHERE Customer = ?";
        }
        try {
        
           Connection con= JDBC_connector.connector();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, input);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
               
                String pass = rs.getString("password");
                if (password.equals(pass)) {
                    System.out.println("USER LOGIN SUCCESSFULLY....");
                    welcome_shop.Show_product(input);
                

                } else {

                    System.out.println("INVALID PASSWORD.\n");
                    RETRY();
                }
            } else {

                System.out.println("MEMEBER ID/NAME NOT FOUND.\n");
                RETRY();
            }
        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println("invalid choise");
            Login.log_in();
        }

    }

    public static boolean isInteger(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void RETRY() {
        System.out.println("---PRESS NUMBER FOR SELECTION---");

        System.out.print("1 -> RETRY \n2 -> HOME MENU \n3 -> EXIT \n  -> ");
        int option = sc.nextInt();
        if (option == 1) {
            Login.log_in();
        } else if (option == 2) {
            Manage.information();
        } else {
            System.out.println("THANK YOU FOR BELIEVING US");
            System.out.println("-----HAVE A GREAT DAY-----");
            System.out.println("------------BYE------------");
            System.exit(0);
        }
    }
}

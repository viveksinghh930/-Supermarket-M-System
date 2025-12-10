import java.io.Console;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Manager_checking {
    static Scanner sc = new Scanner(System.in);

    public static void check_Manager() {

        System.out.println("ENTER PASSWORD TO COMFIRM YOU ARE ADMIN");
        Console console = System.console();
        char[] ch = console.readPassword();
        String pass = String.valueOf(ch);
        int r = Manage.checkFormate(pass);
        if (r == 12345) {
            check_ID();

        } else {
            System.out.println("INCORRECT PASSWORD ");
            System.out.println("1. Enter password");
            System.out.println("2. Exit");
            String c = sc.nextLine();
            int c1 = Manage.checkFormate(c);
            if (c1 == 1) {
                Manager.Manager_info();

            } else {
                Manage.information();
            }
        }
    }

    public static void check_ID() {

        System.out.println("hey! ADMIN ");
        System.out.println("ENTER YOUR CORRECT DETAILS \n");
        System.out.println("ENTER MANAGER ID -> ");
        String id = sc.next();
        System.out.println("ENTER PASSWORD -> ");
        Console console = System.console();
        char[] ch = console.readPassword();
        String pass = String.valueOf(ch);
        verifyManager(id, pass);
    }

    public static void verifyManager(String id, String pass) {
        try {
            Connection con = JDBC_connector.connector();
            
            String query = "SELECT password FROM manager WHERE Manager_id= ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                if (storedPassword.equals(pass)) {
                    System.out.println("Manager verified successfully.");
                    Manager.Manager_Data();
                } else {
                    System.out.println("INCORRECT PASSWORD");
                    System.out.println("PASSWORD : " + pass);
                    check_ID();
                }
            } else {
                System.out.println("INCORRECT MANAGER ID");
                System.out.println("MANAGER ID : " + id);
                check_ID();
            }
        } catch (Exception e) {
            System.out.println("---EXCEPTION---");
            System.out.println(e);
        }
    }
}

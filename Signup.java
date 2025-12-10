import java.io.Console;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;
import java.util.Scanner;

// import com.mysql.cj.x.protobuf.MysqlxCrud.Order;

public class Signup {
    static Scanner sc = new Scanner(System.in);

    public static void Sign_up() {
        System.out.println("---WELCOME TO SIGN UP---");
        System.out.println("ENTER YOUR NAME : ");
        String name = sc.next().toUpperCase();
        System.out.println("ENTER PASSWORD : ");
        Console console = System.console();
        char[] ch = console.readPassword();
        String password = String.valueOf(ch);

        Random random = new Random();
        char[] digits = new char[6];
        digits[0] = (char) (random.nextInt(9) + '1');
        for (int i = 1; i < 6; i++) {
            digits[i] = (char) (random.nextInt(10) + '0');

        }
        int Customar_ID = Integer.parseInt(new String(digits));
        System.out.println("CUSTOMER ID -> " + Customar_ID);
        System.out.println("PASSWORD -> " + password);

        try {

            Connection cn = JDBC_connector.connector();

            PreparedStatement ps = cn
                    .prepareStatement("insert into Customer (Customer,Password,Customar_ID) VALUES (?, ?, ?) ");
            ps.setString(1, name);
            ps.setString(2, password);
            ps.setInt(3, Customar_ID);
            int i = ps.executeUpdate();
            if (i == 0) {
                System.out.println("operation faild");

            } else if (i == 1) {
                System.out.println("operation sucsed");
                welcome_shop.Show_product(name);

            } else {
                System.out.println("Unexpected error ");
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }
}

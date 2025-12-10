import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class welcome_shop {

    static Scanner sc = new Scanner(System.in);
    static String Product_name;

    // public static void main(String[] args) {
    //    Show_product();
    //  }
    public static void Show_product(String user_name) {
        try {
            System.out.println("WELCOME TO SHOP");

            Connection con = JDBC_connector.connector();
            PreparedStatement ps = con.prepareStatement("select * from Show_product");
            ResultSet resultSet = ps.executeQuery();

            System.out.println(
                    "+---------------------------------------------------------------+");
            System.out.printf("| %-5s | %-35s | %-15s | %n",
                    "S_No", "Product_name", "Product_price");

            System.out.println(
                    "+---------------------------------------------------------------+");
            while (resultSet.next()) {

                int S_No = resultSet.getInt("S_No");
                Product_name = resultSet.getString("Product_name");
                int Product_price = resultSet.getInt("Product_price");

                System.out.printf("| %-5s | %-35s | %-15s | %n",
                        S_No, Product_name, Product_price);

            }

            System.out.println(
                    "+---------------------------------------------------------------+");

            ResultSet resultSet1 = ps.executeQuery();
            System.out.print("ENTER A PRODUCT NAME : ");
            String check = sc.nextLine();
            // sc.next();

            while (resultSet1.next()) {
                String prod = resultSet1.getString("product_name");
                if (prod.equalsIgnoreCase(check)) {
                    // System.out.println(check);
                    customar_select.select_product(check,user_name);
                }
            }
            Show_product(user_name);
        } catch (Exception e) {
            // e.printStackTrace();
            // System.out.println(e);
            System.out.println("EXCEPION ..");
            Show_product(user_name);


        }
    }

}

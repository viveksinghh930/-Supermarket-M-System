import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class customar_select {
    static int qun = 0;
    static Scanner sc = new Scanner(System.in);
    

    public static void select_product(String type,String user_name) {

        try {

            Connection con = JDBC_connector.connector();

            String query = "SELECT * FROM super_market.product where product_type=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            System.out.println(
                    "---------------------------------------------------------------------------------------------------------------+");
            System.out.printf("| %-5s | %-35s | %-20s | %-8s | %-10s | %-15s |%n",
                    "S_No", "Product Name", "Product Type", "Price", "Quantity", "Description");

            System.out.println(
                    "---------------------------------------------------------------------------------------------------------------+");

            // Print table rows
            while (rs.next()) {
                int S_No = rs.getInt("S_No");
                String product_Name = rs.getString("product_Name");
                String product_type = rs.getString("product_type");
                int price = rs.getInt("price");
                int quantity = rs.getInt("Quantity");
                String Description = rs.getString("Description");

                System.out.printf("| %-5s | %-35s | %-20s | %-8s | %-10s | %-15s |%n",
                        S_No, product_Name, product_type, price, quantity, Description);

            }

            // Print bottom line
            System.out.println(
                    "---------------------------------------------------------------------------------------------------------------+");

            ShopCalculator1.product_select(user_name);

        } catch (Exception e) {
        
            System.out.println("INVALID OPTION");
            welcome_shop.Show_product(user_name);

        }
    }

}

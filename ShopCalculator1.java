import java.sql.*;
import java.util.*;

public class ShopCalculator1 {
    static List<ProductOrder> orders = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static Connection con = JDBC_connector.connector();

    public static void product_select(String user_name) {
        System.out.print("Enter product name: ");
        String productName = sc.nextLine();
        sc.nextLine();
        System.out.print("Enter quantity of the product: ");
        int quantity = sc.nextInt();
        if (quantity < 1) {
            System.out.println("plese dont enter negetiv number ");
            product_select(user_name);

        }

        calculateTotal(productName, quantity,user_name);
    }

    public static void calculateTotal(String ProductName, int inputQuantity,String user_name) {
        String selectSQL = "SELECT product_name, price, quantity FROM Product WHERE product_name = ?";

        try {
            Connection con = JDBC_connector.connector();
            PreparedStatement selectPS = con.prepareStatement(selectSQL);
            selectPS.setString(1, ProductName);
            ResultSet rs = selectPS.executeQuery();
            if (rs.next()) {
                String pname = rs.getString("product_name");
                int price = rs.getInt("price");
                int quantityDb = rs.getInt("quantity");

                if (inputQuantity > quantityDb) {
                    System.out.println("Not enough stock for product: " + ProductName);
                    System.out.println("please select another product ");
                    // welcome_shop.Show_product(user_name);
                    Manage.information();


                 

                }

                System.out.println("YOUR SHOPPING TROLLEY : ");
                System.out.println("Product: " + pname +
                        ", Quantity: " + inputQuantity +
                        ", Price per unit: " + price);
                confrimProduct(ProductName, inputQuantity, price, quantityDb,user_name);
            } else {
                System.out.println("PLEASE ENTER VAILD NAME : ");
                product_select(user_name);

            }
        } catch (Exception e) {
            System.out.println("invalid choise");
            product_select(user_name);
        }

    }

    public static void confrimProduct(String productName, int quantity, int price, int quantityDb,String user_name) {
        System.out.println("CONFRIMATION PRODUCT (yes/no)");
        String confim = sc.next();
        if (confim.equalsIgnoreCase("yes")) {
            orders.add(new ProductOrder(productName, quantity, price,user_name));
            // showMenu(orders);
            printBill(orders);
        } else if (confim.equalsIgnoreCase("no")) {
            System.out.println("PLEASE SELECT OPTION ");
            System.out.println("1. DO YOU WANT TO ADD QUANTITY ");
            System.out.println("2. DO YOU WANT TO REMOVE QUANTITY ");
            // System.out.println("3. DO YOU WANT TO CHOOSE ANOTHER PRODUCT ");
            System.out.print(" -> ");
            String ch = sc.next();
            int choise = Manage.checkFormate(ch);
            if (choise == 1) {
                System.out.println("ENTER YOUR QUANTITY TO ADD YOUR TORLI : ");
                int addQuantity = sc.nextInt();
                int newQuantity = quantity + addQuantity;
                if (newQuantity > quantityDb) {
                    System.out.println("Not enough stock for product: " + productName);
                    System.out.println("please select another product ");
                    welcome_shop.Show_product(user_name);
                }
                orders.add(new ProductOrder(productName, newQuantity, price,user_name));
                showMenu(orders,user_name);
            } else if (choise == 2) {
                System.out.println("ENTER YOUR QUANTITY TO REMOVE YOUR TORLI : ");
                int removeQuantity = sc.nextInt();
                int newQuantity = quantity - removeQuantity;
                orders.add(new ProductOrder(productName, newQuantity, price,user_name));
                showMenu(orders,user_name);

            }
            // else if (choise == 3) {
            // orders.add(new ProductOrder(productName, quantity, price));
            // confrimProduct(productName, quantity, price);
            // welcome_shop.Show_product();

            // }
            else {
                confrimProduct(productName, quantity, price, quantityDb,user_name);
            }

        } else {
            System.out.println("INVAILD CAMMAND");
            confrimProduct(productName, quantity, price, quantityDb,user_name);
            return;
        }

    }

    public static void showMenu(List<ProductOrder> orders,String user_name) {

        System.out.println("1. SHOW BILL ");
        // System.out.println("2. EXIT ");
        System.out.println("2. DO YOU WANT TO CHOOSE ANOTHER PRODUCT ");

        int no = sc.nextInt();
        sc.nextLine(); // Consume newline

        switch (no) {
            case 1:
                printBill(orders);
                break;
            case 2:
                // Manage.information();

                welcome_shop.Show_product(user_name);       //?????????????????????????????????????
                break;
            default:
                System.out.println("Invalid command");
                showMenu(orders,user_name);
                break;
        }
    }

    public static void printBill(List<ProductOrder> orders) {
        int grandTotal = 0;
        updateQuantity(orders);
        System.out.println("\n----- Bill -----");

        for (ProductOrder order : orders) {

            int List_price = order.getPrice();
            int List_quantity = order.getQuantity();
            int totalPrice = List_price * List_quantity;
            grandTotal = grandTotal + totalPrice;

            System.out.println("Product Name: " + order.getProductName() + " Quantity : " + order.getQuantity()
                    + " total : " + totalPrice);
        }
        System.out.println("\nGrand Total: " + grandTotal);

        try {
            

            String query = "INSERT INTO tranaction(product_name, quantity, Price_total,user_name)VALUES (?, ?, ?, ?)";                     //strt code ..................................
           
           
            PreparedStatement ps = con.prepareStatement(query);

            for (ProductOrder order : orders) {

                ps.setString(1, order.getProductName());
                ps.setInt(2, order.getQuantity());
                ps.setInt(3, grandTotal);
                ps.setString(4, order.getUserName());
                // ps.setString(5, );
                ps.addBatch();
            }
            int[] results = ps.executeBatch();

            for (int result : results) {
                if (result == PreparedStatement.SUCCESS_NO_INFO) {
                    System.out.println("Row inserted successfully.");

                } else if (result == PreparedStatement.EXECUTE_FAILED) {
                    System.out.println("Failed to insert row.");
                }
            }
            con.close();
            Manage.information();
            // vivek();
        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    // public static void vivek() {
    // System.out.println("1.exit ");
    // int a = sc.nextInt();
    // switch (a) {
    // case 1:
    // Manage.information();

    // break;

    // default:
    // System.out.println("enter velid option ");
    // vivek();
    // break;
    // }
    // }

    public static void updateQuantity(List<ProductOrder> orders) {
        try {
            for (ProductOrder order : orders) {
                String selectSQL = "SELECT  quantity FROM Product WHERE product_name = ?";
                PreparedStatement ps1 = con.prepareStatement(selectSQL);
                ps1.setString(1, order.getProductName());
                ResultSet rs = ps1.executeQuery();
                while (rs.next()) {
                    int quantityDb = rs.getInt("quantity");
                    int quantity = order.getQuantity();
                    int newQuantity = quantityDb - quantity;
                    // update quantity
                    String updateSQL = "UPDATE Product SET quantity = ? WHERE product_name = ?";
                    PreparedStatement updatePS = con.prepareStatement(updateSQL);
                    updatePS.setInt(1, newQuantity);
                    updatePS.setString(2, order.getProductName());
                    int updateCount = updatePS.executeUpdate();
                    if (updateCount > 0) {
                        System.out.println("Successfully updated quantity for product: " +
                                order.getProductName());
                    }
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Getter and setter methods
    static class ProductOrder {
        private String productName;
        private int quantity;
        private int price;
        private String user_name;

        public ProductOrder(String productName, int quantity, int price,String user_name) {
  
            this.productName = productName;
            if(quantity>=0){
 
                this.quantity = quantity;
            }else{
                // System.out.println("EXception l............");
                System.out.println("QUANTITY is Invalid...");
                welcome_shop.Show_product(user_name);
            }
         
            this.price = price;
            this.user_name=user_name;
        }

        public String getProductName() {
            return productName;
        }

        public int getQuantity() {
            return quantity;
        }

        public int getPrice() {
            return price;
        }
      public String getUserName(){
        return user_name;
      }
        public String toString() {
            return "ProductOrder{" +
                    "productName='" + productName + '\'' +
                    ", quantity=" + quantity +
                    ", price=" + price +
                    ", user_name="+user_name+
                    '}';
        }
    }

}

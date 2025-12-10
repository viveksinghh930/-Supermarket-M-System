import java.net.Socket;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Manager {
    static Connection con = JDBC_connector.connector();
    static ResultSet resultSet;

  
    static Scanner sc = new Scanner(System.in);

    public static void Manager_info() {
        while (true) {
            Manager_checking.check_Manager();

        }
    }

    public static void Manager_Data() {
        System.out.println();
        notification();
        System.out.println();

        System.out.println("-----------------WELCOME TO ADMIN --------------");

        System.out.println("1. -> ADD PRODUCT...");
        System.out.println("2. -> REMOVE PRODUCT...");
        System.out.println("3. -> Update product");
        System.out.println("4. -> VIWE ALL AVAIABLE PRODUCTS... ");
        System.out.println("5. -> VIWE ALL REGISTER VIEW CUSTOMER...");
        System.out.println("6. -> SHOW TRANSACTION DETAILS ...");
        System.out.println("7. -> LOG OUT...");
        System.out.print("   -> ");

        String st = sc.next();

        int choice = Manage.checkFormate(st);
        if (choice == 1) {
            System.out.println("ADD PRODUCT IN YOUR SHOP\n");
            addProduct();
            Manager_Data();
        } else if (choice == 2) {
            System.out.println("1. -> product delete from main table :");
            System.out.println("2. -> product delete from product type from product table :");
            String a = sc.next();
            int bcd = Manage.checkFormate(a);
           
            switch (bcd) {
                case 1:
                    removeProduct1();

                    break;
                case 2:
                    removeProduct();
                    Manager_Data();

                    break;

                default:
                    System.out.println("invalid command ");
                    Manager_Data();
                    break;
            }
        } else if (choice == 3) {
            System.out.println("UPDATE PRODUCT ");
            updateProduct();
            Manager_Data();
        } else if (choice == 4) {
            System.out.println("VIEW ALL AVAILABLE PRODUCTS");
            view_Product();
            Manager_Data();
        } else if (choice == 5) {
            System.out.println("VIEW ALL REGISTERED CUSTOMERS");
            REGISTER_customar();
            Manager_Data();
        } else if (choice == 6) {
            System.out.println("SHOW TRANSACTION DETAILS");
            TRANSACTION_detail();
            Manager_Data();
        } else if (choice == 7) {
            Manage.information();
        } else {
            System.out.println("Invalid choice. Please select a valid option.");
            Manager_Data();
        }

    }

    public static void addProduct() {
        int Quantity=0;

        try {
        System.out.print("ENTER A PRODUCT TYPE : ");
        String type = sc.next();
        System.out.print("ENTER A PRODUCT NAME : ");
        String Product_name = sc.next();
        System.out.print("ENTER A PRODUCT PRICE : ");
        String k =sc.next();
        int price = Integer.parseInt(k);
        System.out.print("ENTER A QUANTITY : ");
        
             Quantity = sc.nextInt();
     
        
        System.out.print("ENTER A PRODUCT DESCRIPTION : ");
        sc.nextLine();
        String Description = sc.nextLine();
        // sc.nextLine();
     
            String query = "insert into product (product_Name,product_type,price,Quantity,Description) values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, Product_name);
            ps.setString(2, type);
            ps.setInt(3, price);
            ps.setInt(4, Quantity);
            ps.setString(5, Description);
            int testquary = ps.executeUpdate();
            if (testquary == 0) {

                System.out.println("-----PRODUCT OPERATION FAILED-----");
                Manager_Data();

            } else if (testquary == 1) {

                String query1 = "insert into show_product (Product_name, Product_price) values(?,?)";
                PreparedStatement ps1 = con.prepareStatement(query1);
                ps1.setString(1, type);
                ps1.setInt(2, price);
                int i = ps1.executeUpdate();
                if (i > 0) {
                    System.out.println("--x---OPERATION SUCSEED-----");
                    Manager_Data();
                } else {
                    System.out.println("-----SHOW PRODUCT OPERATION FAILED-----");
                    Manager_Data();

                }
            } else {
                System.out.println("---UNEXPECTED ERROR OCCURS---");
                Manager_Data();
            }

        } catch (Exception e) {
            System.out.println("---Exeception in aadding data to server---");
            // System.out.println(e);
            Manager_Data();
        }

    }

    public static void TRANSACTION_detail() {

        try {
            String query = "SELECT * FROM super_market.tranaction";
            PreparedStatement ps = con.prepareStatement(query);

            resultSet = ps.executeQuery();

            System.out.println(
                    "+---------------------------------------------------------------------------------+");
            System.out.printf("| %-25s | %-10s | %-10s | %-25s | %n",
                    "ProductName", "Quantity", "TotalPrice", "Userid");

            System.out.println(
                    "+---------------------------------------------------------------------------------+");

            while (resultSet.next()) {
                String productName = resultSet.getString("product_name");
                int quantity = resultSet.getInt("quantity");
                int totalPrice = resultSet.getInt("price_total");
                String userName = resultSet.getString("user_name");

                System.out.printf("| %-25s | %-10d | %-10d | %-25s | %n", productName,
                        quantity, totalPrice, userName);
            }

            System.out.println(
                    "+---------------------------------------------------------------------------------+");

        } catch (Exception e) {

            System.out.println(e);

        }

    }

    public static void view_Product() {
        try {

            String sql = "SELECT * FROM super_market.product";
            PreparedStatement ps = con.prepareStatement(sql);
            resultSet = ps.executeQuery();

            System.out.println(
                    "+-------------------------------------------------------------------------------------------------------------------+");
            System.out.printf("| %-5s | %-20s | %-20s | %-8s | %-10s | %-35s |%n",
                    "S_No", "Product Name", "Product Type", "Price", "Quantity", "Description");

            System.out.println(
                    "+-------------------------------------------------------------------------------------------------------------------+");

            // Print table rows
            while (resultSet.next()) {

                int S_No = resultSet.getInt("S_No");
                String productName = resultSet.getString("product_Name");
                String productType = resultSet.getString("product_type");
                int price = resultSet.getInt("price");
                int quantity = resultSet.getInt("Quantity");
                String Description = resultSet.getString("Description");

                System.out.printf("| %-5s | %-20s | %-20s | %-8s | %-10s | %-35s |%n",
                        S_No, productName, productType, price, quantity, Description);
            }

            // Print bottom line
            System.out.println(
                    "+-------------------------------------------------------------------------------------------------------------------+");

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    // public static void Remove_data() {
    // Scanner sc = new Scanner(System.in);
    // try {
    // System.out.println("Enter Product Name : ");
    // String remov = sc.next();

    // Connection con = JDBC_connector.connector();
    // PreparedStatement ps = con.prepareStatement("DELETE FROM show_product WHERE
    // Product_name=? OR ");
    // ps.setString(1, remov);
    // ps.executeUpdate();
    // System.out.println("done1");
    // PreparedStatement psn = con.prepareStatement("DELETE FROM product WHERE
    // product_type=?");

    // psn.setString(1, remov);

    // psn.executeUpdate();
    // System.out.println("done2");

    // } catch (Exception e) {
    // Remove_data();
    // }

    // }

    public static void removeProduct() {
        System.out.println("---------REMOVE PAGE---------");
        System.out.print("ENTER PRODUCT NAME only -> ");
        String name = sc.next();
        // String name1=name;

        // String query1;

        // if (isInteger(name)) {
        // query = "DELETE FROM product WHERE S_No = ?";
        // query1 ="DELETE FROM show_product WHERE S_No = ?";

        // } else {
        // Otherwise, treat it as a first name
        String query = "DELETE FROM product WHERE product_Name = ?";
        // query1 = "DELETE FROM show_product WHERE product_Name = ? ";

        // }
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            int rowsAffected = ps.executeUpdate();
            // PreparedStatement ps1 = con.prepareStatement(query1);
            // ps1.setString(1, name1);
            // int re = ps1.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Product removed successfully.");

            } else {
                System.out.println("No Product found ");
            }

        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        }
    }
    // Connection con = null; // Obtain your connection instance
    // Scanner sc = new Scanner(System.in);

    // public static void removeProduct() {
    // System.out.println("---------REMOVE PAGE---------");
    // System.out.print("ENTER PRODUCT name / ID -> ");
    // String name = sc.nextLine();

    // try {
    // // Check karen agar input integer hai
    // if (isInteger(name)) {
    // int productId = Integer.parseInt(name);

    // // Pehle Table 2 se delete karein
    // String query2 = "DELETE FROM product WHERE S_No = ?";
    // PreparedStatement ps2 = con.prepareStatement(query2);
    // ps2.setInt(1, productId);
    // ps2.executeUpdate();

    // // Check karen agar Table 2 me same type ke koi aur products hain
    // String typeQuery = "SELECT DISTINCT Product_Type FROM product WHERE S_No =
    // ?";
    // PreparedStatement typePs = con.prepareStatement(typeQuery);
    // typePs.setInt(1, productId);
    // ResultSet rs = typePs.executeQuery();

    // if (rs.next()) {
    // String productType = rs.getString("Product_Type");

    // // Check karen agar same type ke koi aur products hain
    // String checkTypeQuery = "SELECT COUNT(*) FROM product WHERE Product_Type =
    // ?";
    // PreparedStatement checkTypePs = con.prepareStatement(checkTypeQuery);
    // checkTypePs.setString(1, productType);
    // ResultSet typeCountRs = checkTypePs.executeQuery();

    // if (typeCountRs.next() && typeCountRs.getInt(1) == 0) {
    // // Agar koi aur products of this type nahi hain, tab Table 1 se remove karein
    // String query1 = "DELETE FROM show_product WHERE S_No = ?";
    // PreparedStatement ps1 = con.prepareStatement(query1);
    // ps1.setInt(1, productId);
    // ps1.executeUpdate();
    // }
    // }
    // } else {
    // // Agar input integer nahi hai, to assume karen ki yeh product name hai
    // String query1 = "DELETE FROM show_product WHERE Product_Name = ?";
    // PreparedStatement ps1 = con.prepareStatement(query1);
    // ps1.setString(1, name);
    // int rowsAffected1 = ps1.executeUpdate();

    // // Table 2 se delete karein jahan Product_Name match karta hai
    // String query2 = "DELETE FROM product WHERE Product_Name = ?";
    // PreparedStatement ps2 = con.prepareStatement(query2);
    // ps2.setString(1, name);
    // int rowsAffected2 = ps2.executeUpdate();

    // if (rowsAffected1 > 0 || rowsAffected2 > 0) {
    // System.out.println("Product removed successfully.");
    // } else {
    // System.out.println("No Product found.");
    // }
    // }
    // } catch (SQLException e) {
    // System.out.println("SQL Exception: " + e.getMessage());
    // }
    // }

    private static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void removeProduct1() {
        try {

            String sql = "SELECT * FROM super_market.Show_product";
            PreparedStatement ps = con.prepareStatement(sql);
            resultSet = ps.executeQuery();

            System.out.println(
                    "+------------------------------------------------------------------------------------------------------------------------+");
            System.out.printf("| %10s | %-20s | %-20s  |%n",
                    "S_No", "Product_Name", "Product_price");

            System.out.println(
                    "+------------------------------------------------------------------------------------------------------------------------+");

            // Print table rows
            while (resultSet.next()) {

                int No = resultSet.getInt("S_No");
                String productName = resultSet.getString("Product_name");
                int price = resultSet.getInt("Product_price");

                System.out.printf("| %10s | %-20s | %-20s |%n",
                        No, productName, price);
            }

            // Print bottom line
            System.out.println(
                    "+------------------------------------------------------------------------------------------------------------------------+");

        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println("invalid choise");
            removeProduct1();

        }

        System.out.print("ENTER PRODUCT NAME only -> ");
        String name = sc.next();
        String query = "DELETE FROM show_product WHERE Product_name = ?";

        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Product removed successfully.");
                Manager_Data();

            } else {
                System.out.println("No Product found ");
                Manager_Data();

            }

        } catch (SQLException e) {
            // System.out.println("SQL Exception: " + e.getMessage());
            System.out.println("invalid choise");
            removeProduct1();
        }

    }

    /*
     * System.out.println("---------REMOVE PAGE---------");
     * System.out.print("ENTER PRODUCT name  / ID -> ");
     * String name = sc.nextLine();
     * 
     * String type1;
     * String query;
     * 
     * if (isInteger(name)) {
     * // If input is an integer, delete by S_No
     * query = "DELETE FROM product WHERE S_No = ?";
     * } else {
     * System.out.println("enter product type");
     * type1 = sc.next();
     * // If input is not an integer, delete by product_Name or product_type
     * query = "DELETE FROM product WHERE product_Name = ? OR product_type = ?";
     * }
     * 
     * try {
     * PreparedStatement ps = con.prepareStatement(query);
     * 
     * if (isInteger(name)) {
     * // Set parameter for S_No
     * ps.setInt(1, Integer.parseInt(name));
     * } else {
     * ps.setString(1, name);
     * ps.setString(2, name);
     * }
     * 
     * int rowsAffected = ps.executeUpdate();
     * 
     * if (rowsAffected > 0) {
     * System.out.println("Product removed successfully.");
     * } else {
     * System.out.println("No Product found.");
     * }
     * 
     * } catch (SQLException e) {
     * System.out.println("SQL Exception: " + e.getMessage());
     * }
     * }
     * 
     * public static boolean isInteger(String input) {
     * try {
     * Integer.parseInt(input);
     * return true;
     * } catch (NumberFormatException e) {
     * return false;
     * }
     * }
     */

    // public static boolean isInteger(String input) {
    // try {
    // Integer.parseInt(input);
    // return true;
    // } catch (NumberFormatException e) {
    // return false;
    // }
    // }
    // public static void main(String[] args) {
    //     updateProduct();
    // }
 
public static void updateProduct() {
        System.out.println("------ WHAT DO YOU WANT TO ADD? ------");
        System.out.println("1. Product Name");
        System.out.println("2. Product Type");
        System.out.println("3. Product Price");
        System.out.println("4. Product Quantity");
        System.out.println("5. Product Description");
    
        System.out.print("CHOOSE AN OPTION (1-5): ");
        String choice2 = sc.next();
        int choice = Manage.checkFormate(choice2);
        sc.nextLine(); // Consume newline
    
        String productName = "", type = "", description = "";
        int price = 0, quantity = 0;
    try{

   
        switch (choice) {
            case 1:
                System.out.print("ENTER PRODUCT NAME: ");
                productName = sc.nextLine();
                break;
            case 2:
                System.out.print("ENTER PRODUCT TYPE: ");
                type = sc.nextLine();
                break;
            case 3:
                System.out.print("ENTER THE PRODUCT NAME WHOSE PRICE YOU WANT TO ADD: ");
                productName = sc.nextLine();
                System.out.print("ENTER PRICE TO ADD: ");
                String p = sc.next();
                price = Integer.parseInt(p);
                break;
            case 4:
                System.out.print("ENTER THE PRODUCT NAME WHOSE QUANTITY YOU WANT TO ADD: ");
                productName = sc.nextLine();
                System.out.print("ENTER QUANTITY TO ADD: ");
                // quantity = sc.nextInt();
                
              

                    String q = sc.nextLine();
                    quantity = Integer.parseInt(q);
               
                break;
            case 5:
                System.out.print("ENTER THE PRODUCT NAME WHOSE DESCRIPTION YOU WANT TO ADD: ");
                productName = sc.nextLine();
                System.out.print("ENTER DESCRIPTION TO ADD: ");
                description = sc.nextLine();
                break;
            default:
                System.out.println("INVALID OPTION. TRY AGAIN.");
                return;
              
        }
    }
    catch(Exception e){

        System.out.println("invalid quentity");
                    updateProduct();
    }
    
        try {
            if (choice == 3) {
                // Check if the product exists and get the current price
                String checkQuery = "SELECT price FROM product WHERE product_Name = ?";
                PreparedStatement checkStmt = con.prepareStatement(checkQuery);
                checkStmt.setString(1, productName);
    
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    // Fetch the current price and add the new price
                    int existingPrice = rs.getInt("price");
                    int newPrice = existingPrice + price;
    
                    // Update the price in the database
                    String updateQuery = "UPDATE product SET price = ? WHERE product_Name = ?";
                    PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                    updateStmt.setInt(1, newPrice);
                    updateStmt.setString(2, productName);
    
                    int updateResult = updateStmt.executeUpdate();
                    if (updateResult > 0) {
                        System.out.println("PRICE UPDATED SUCCESSFULLY! New price: " + newPrice);
                    } else {
                        System.out.println("FAILED TO UPDATE PRODUCT PRICE.");
                    }
                } else {
                    System.out.println("PRODUCT NOT FOUND! PLEASE ADD THE PRODUCT FIRST.");
                }
            } else if (choice == 4) {
                // Check if the product exists and get the current quantity
                String checkQuery = "SELECT Quantity FROM product WHERE product_Name = ?";
                PreparedStatement checkStmt = con.prepareStatement(checkQuery);
                checkStmt.setString(1, productName);
    
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    // Fetch the current quantity and add the new quantity
                    int existingQuantity = rs.getInt("Quantity");
                    int newQuantity = existingQuantity + quantity;
    
                    // Update the quantity in the database
                    String updateQuery = "UPDATE product SET Quantity = ? WHERE product_Name = ?";
                    PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                    updateStmt.setInt(1, newQuantity);
                    updateStmt.setString(2, productName);
    
                    int updateResult = updateStmt.executeUpdate();
                    if (updateResult > 0) {
                        System.out.println("QUANTITY UPDATED SUCCESSFULLY! New quantity: " + newQuantity);
                    } else {
                        System.out.println("FAILED TO UPDATE PRODUCT QUANTITY.");
                    }
                } else {
                    System.out.println("PRODUCT NOT FOUND! PLEASE ADD THE PRODUCT FIRST.");
                }
            } else if (choice == 5) {
                // Check if the product exists and get the current description
                String checkQuery = "SELECT Description FROM product WHERE product_Name = ?";
                PreparedStatement checkStmt = con.prepareStatement(checkQuery);
                checkStmt.setString(1, productName);
    
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    // Fetch the current description and append the new description
                    String existingDescription = rs.getString("Description");
                    String newDescription = existingDescription + " " + description;
    
                    // Update the description in the database
                    String updateQuery = "UPDATE product SET Description = ? WHERE product_Name = ?";
                    PreparedStatement updateStmt = con.prepareStatement(updateQuery);
                    updateStmt.setString(1, newDescription);
                    updateStmt.setString(2, productName);
    
                    int updateResult = updateStmt.executeUpdate();
                    if (updateResult > 0) {
                        System.out.println("DESCRIPTION UPDATED SUCCESSFULLY! New description: " + newDescription);
                    } else {
                        System.out.println("FAILED TO UPDATE PRODUCT DESCRIPTION.");
                    }
                } else {
                    System.out.println("PRODUCT NOT FOUND! PLEASE ADD THE PRODUCT FIRST.");
                }
            } else {
                // Insert new product logic (if required)
                String insertQuery = "INSERT INTO product (product_Name, product_type, price, Quantity, Description) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement insertStmt = con.prepareStatement(insertQuery);
                insertStmt.setString(1, productName);
                insertStmt.setString(2, type.isEmpty() ? "default_type" : type);
                insertStmt.setInt(3, price == 0 ? 0 : price);
                insertStmt.setInt(4, quantity == 0 ? 0 : quantity);
                insertStmt.setString(5, description.isEmpty() ? "default_description" : description);
    
                int insertResult = insertStmt.executeUpdate();
                if (insertResult > 0) {
                    System.out.println("NEW PRODUCT ADDED SUCCESSFULLY!");
                } else {
                    System.out.println("FAILED TO ADD NEW PRODUCT.");
                }
            }
        } catch (Exception e) {
            System.out.println("--- EXCEPTION OCCURRED ---");
            System.out.println(e);
        }
    }























    public static void REGISTER_customar() {
        try {
            Connection con = JDBC_connector.connector();
            PreparedStatement ps = con.prepareStatement("select * from customer");
            ResultSet resultSet = ps.executeQuery();

            System.out.println(
                    "+---------------------------------------------------------------------------------+");
            System.out.printf("| %-5s | %-35s | %-15s | %n",
                    "S_No", "Customer", "Customar_ID");

            System.out.println(
                    "+---------------------------------------------------------------------------------+");
            while (resultSet.next()) {

                int S_No = resultSet.getInt("S_No");
                String Customer = resultSet.getString("Customer");
                // int Password = resultSet.getInt("Password");
                int Customar_ID = resultSet.getInt("Customar_ID");

                System.out.printf("| %-5s | %-35s  | %-15s | %n",
                        S_No, Customer, Customar_ID);

            }

            System.out.println(
                    "+---------------------------------------------------------------------------------+");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e);

        }

    }

    public static void notification() {
        try {

            PreparedStatement p = con.prepareStatement("SELECT S_No, product_name, quantity FROM product");
            ResultSet r = p.executeQuery();

            while (r.next()) {
                int id_product = r.getInt("S_No");
                String proName = r.getString("product_name");
                int quantity = r.getInt("quantity");

                if (quantity <= 5) {
                    System.out.println(id_product + " , " + proName + " THIS PRODUCTY QUNTITY IS LOW");

                }
            }

            r.close();
            p.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

}
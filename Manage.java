import java.util.Scanner;

public class Manage {

   static Scanner sc = new Scanner(System.in);

   public static void information() {

      while (true) {
         System.out.println("---WELCOME TO SHOP---");
         System.out.println("1.-> ADMIN ");
         System.out.println("2.-> LOGIN ");
         System.out.println("3.-> SIGN UP ");
         System.out.println("4.-> EXIT ");
         System.out.print("  ->");
         String check = sc.nextLine();
         int choice = checkFormate(check);
         switch (choice) {
            case 1:
               Manager.Manager_info();
               break;
            case 2:
               Login.log_in();
               break;
            case 3:
               Signup.Sign_up();
               break;
            case 4:
               System.out.println("THANK YOU FOR BELIEVING US");
               System.out.println("-----HAVE A GREAT DAY-----");
               System.out.println("------------BYE------------");
               System.exit(0);
               break;
            case 5:
               System.out.println("INVAILD COMMAND");
               information();
               break;
         }

      }

   }

   public static int checkFormate(String check) {
      try {
         int ans = Integer.parseInt(check);
         return ans;
      } catch (Exception e) {
         return 99;
      }
   }
}

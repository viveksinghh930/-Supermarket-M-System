import java.io.Console;
import java.util.Scanner;

public class Login {
    static Scanner sc = new Scanner( System.in);
    public static void log_in(){
        System.out.println("---WELCOME TO LOGIN PAGE---");
        System.out.print("ENTER YOUR ID -> ");
        String info = sc.next().toUpperCase(); 
        System.out.print("ENTER PASSWORD -> ");
        Console con = System.console();
        char[] ch = con.readPassword();
        String pass = String.valueOf(ch);
        
       Logchack.check_User(info,pass);   
    
      
    }



    
}

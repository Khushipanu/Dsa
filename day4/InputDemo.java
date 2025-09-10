import java.util.Scanner;
import java.io.Console;

public class InputDemo {
    public static void main(String[] args) {
        // ----------- Using Scanner Class -------------
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Using Scanner Class ===");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hello " + name + ", you are " + age + " years old.");

        // ----------- Using Console Class -------------
        System.out.println("\n=== Using Console Class ===");

        Console con = System.console();
        if(con != null) {   // Console available (works in terminal/command prompt, not in IDEs like Eclipse or IntelliJ)
            String cname = con.readLine("Enter your name: ");
            char[] pwd = con.readPassword("Enter your password (hidden): ");

            System.out.println("Welcome " + cname + ", your password length is " + pwd.length);
        } else {
            System.out.println("Console not available! Run in terminal to see Console demo.");
        }

        sc.close();
    }
}

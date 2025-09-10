import java.io.*;
public class Cons {
    public static void main(String[] args) {
        Console obj=System.console();
        String name=obj.readLine("enter uour name");
        System.out.println(name);
        char [] password=obj.readPassword("enter pass");
        System.out.println(password);



        Console obj1=System.console();
        String name1=obj.readLine("enter foef");
        char []pass=obj1.readPassword("enter password");
    }
    
}

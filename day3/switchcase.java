import java.util.*;
public class switchcase{
    public static void main(String args[]) {
        int a=3;
        int b=4;
        char operator='+';
        switch(operator) {
            case '+' : System.out.println(a+b);
                    break;
            case '-': System.out.println(a-b);
                    break;
            case '*': System.out.println(a*b);
                    break;
        
           default: System.out.println(a/b);
                 }
       }
  }
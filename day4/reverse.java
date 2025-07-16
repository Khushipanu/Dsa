import java.util.*;
public class reverse{
    public static void main(String args[]) {
        System.out.println("enter n");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int reverse=0;
        // while(n>0) {
        // int rem=n%10;
        // reverse=(reverse*10)+rem;
        // n=n/10;
        // }
        // System.out.print("number is :" +reverse);
        
        while(n>0) {
            int lastDigit=n%10;
            System.out.print(lastDigit+ " ");
            n=n/10;
        }
        System.out.println();
    }
}
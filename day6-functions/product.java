import java.util.*;
public class product {
    public static int multiply(int x,int y) {
        int p=x*y;
        return p;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        int pr=multiply(4,5);
        System.out.println("product is :" +pr);
    }
    
}

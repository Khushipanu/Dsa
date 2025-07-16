import java.util.*;

public class prime2 {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean isPrime=true;
        if(n==2) {
            System.out.print("number is prime");
        }
        for(int i=2;i<=n-1;i++) {
            if(n%i==0){
                isPrime=false;
            }
        }
        if(isPrime==true) {
            System.out.println("n is prime");
        }
        else{
            System.out.print("number is non prime");
        }
    }
    
}

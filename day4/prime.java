import java.util.*;
public class prime {
    public static void main(String args[]){
        System.out.print("enter number");
        Scanner sc= new Scanner( System.in);
        int n=sc.nextInt();
        int count=0;
        for(int i=1; i<=n; i++) {
        
        if(n%i==0) {
            count++;
        }
    }
    
        if(count==2) {
            System.out.print("number is prime");

        }
        else{
            System.out.print("non prime");
        }
    }
    
}

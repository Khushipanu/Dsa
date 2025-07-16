import java.util.*;                         //keep taking input and print except multiples of 10
public class continueIte {
    public static void main(String args[]) {
            Scanner sc=new Scanner(System.in);
           
            
            do{
                System.out.print("enter your number");
                int n=sc.nextInt();
                 
                 if(n%10==0) {
                    continue;
                 }
                 System.out.println("number was :" +n);
            }
            while(true);
    }
    
}

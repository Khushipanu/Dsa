import java.util.*;
public class diamond {
    public static void pattern(int n) {
        for(int i=1; i<=n; i++) {                    //outer loop
            for(int j=1; j<=(n-i); j++) {            //spaces
                System.out.print(" "); 

            }
            for(int j=1; j<=(2*i)-1; j++) {
                
                    System.out.print("*");
                

            }
            System.out.println();
        }
        for(int i=n; i>=1; i--) {                    //outer loop
            for(int j=1; j<=(n-i); j++) {            //spaces
                System.out.print(" "); 

            }
            for(int j=1; j<=(2*i)-1; j++) {
                
                    System.out.print("*");
                

            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        pattern(5);
    }
    
}

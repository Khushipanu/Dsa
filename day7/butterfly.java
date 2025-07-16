import java.util.*;
public class butterfly {
    public static void butterf(int n) {
        for(int i=1;i<=n; i++) {
            //stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //spaces (2*(n-i))
            for(int j=1; j<=2*(n-i);j++){
                System.out.print(" ");
            }
            //stars again
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //second half
        for(int i=n;i>=1; i--) {
            //stars
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            //spaces (2*(n-i))
            for(int j=1; j<=2*(n-i);j++){
                System.out.print(" ");
            }
            //stars again
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    public static void main(String args[]){
        butterf(4);
    }


    
}

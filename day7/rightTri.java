import java.util.*;

public class rightTri {
    public static void triangle(int n) {
        for(int i=1; i<=n; i++) {           //outer loop

          for(int j=1; j<=(n-i); j++) {     //for spaces
            System.out.print(" ");
          }

            for(int k=1; k<=i; k++) {
                System.out.print("*");
            }
            System.out.println();
          }
       
        }
          
    public static void main(String args[]){
        triangle(4);
    }
    
}

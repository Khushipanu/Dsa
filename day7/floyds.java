import java.util.*;

public class floyds {
    public static void triangle(int n) {
       
        for(int i=1; i<=n; i++) {      
                //outer loop
                 

          for(int j=1; j<=i; j++) {     //for spaces
            if((i+j)%2==0) {
                System.out.print(1);
            }
            else{
                System.out.print(0);
            }
          }
          System.out.println();
        }
      }

           
          
    public static void main(String args[]){
        triangle(4);
    }

    
}

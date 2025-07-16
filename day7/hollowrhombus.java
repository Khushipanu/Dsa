import java.util.*;
public class hollowrhombus {
    public static void pattern(int n){ 
        for(int i=1; i<=n; i++) {                 //outer loop
            for(int j=1; j<=(n-i); j++){            //space
                System.out.print(" ");
            }
            for(int j=1; j<=n; j++) {                    //stars
                if(i==1 || i==n ||j==1 || j==n) {

                System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        pattern(5);
    }
    
}

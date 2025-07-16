import java.util.*;
//sum of first n natural numbers
public class sumN {
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        int sm=n+sum(n-1);
        return sm;
    }

    public static void main(String args[]){
        int n=4;
        System.out.print(sum(n));
    }
    
}

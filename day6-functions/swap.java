import java.util.*;
public class swap {
     public static void swap(int x,int y){
        int t;
        t=x;
        x=y;
        y=t;
        System.out.println("swapped number is "+x + " and"  +y);

     }

    public static void main(String args[]){
        int a=5;
        int b=6;
        swap(a,b);
        
    }
    
}

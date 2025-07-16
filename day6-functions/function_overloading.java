import java.util.*;

public class function_overloading {
    public static void multiply(int x,int y){
        int mul=x*y;
        System.out.println("mul is:" +mul);
        
    }
    public static void multiply(int x,int y,int z) {
        int mul=x*y*z;
        System.out.println("mul is:" +mul);
    }

    public static void main(String args[]) {
        int a=4;
        int b=6;
        int c=2;
        multiply(a,b);
        multiply(a,b,c);
    }
    
}

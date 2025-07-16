import java.util.*;

public class Withreturn {
    public static int add(int x,int y){           //parameters or formal parameters
        int sum=x+y;                   
        return sum;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
       
        int sumA=add(4,5);                        //arguments or actual parameters
        System.out.print("sum is " +sumA);

        
    }
}

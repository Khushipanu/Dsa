import java.util.*;
public class foverloadingdatatype {
    public static int sum(int x,int y){
        return x+y;
    }
    public static int sum(int x,int y,int z) {
        return x+y+z;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int first=sum(a,b);
        int second=sum(a,b,c);
        System.out.println("the sum is:" +first);
        System.out.println("the sum is:" +second);

    }

}

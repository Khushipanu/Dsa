import java.util.*;
public class passFail{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int marks=sc.nextInt();
        String variable=(marks>=33)? "pass": "fail";
        System.out.print("student is:" +variable);
    }
}

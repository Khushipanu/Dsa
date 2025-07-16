import java.util.*;

public class substring {
    public static void main(String args[]){
    //     String str="abcd";
    //     for(int i=0; i<4;i++){
    //         for(int j=i+1; j<5;j++){

    //         System.out.println(str.substring(i,j));
    //     }
    // }
    String s1="hello";
    String s2="hello";
    String str=new String("hello");
    System.out.println(s1==str);  //(==) this only sees if same address
    System.out.println(s1.equals(str)); //this checks complete string

    }
    
}

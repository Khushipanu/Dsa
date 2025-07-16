import java.util.*;
public class dowhile{
    public static void main(String args[]){
        int i=1;
        do{
            System.out.println(i);
            if(i==7) {
                break;
            }
            i++;

        }
        while(i<=10);
    }
}
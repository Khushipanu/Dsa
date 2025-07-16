import java.util.*;
public class pairs {
    public static void pairing(int arr[]){
        int n=arr.length;
        for(int i=0; i<n-1; i++) {
            int current=arr[i];
            for(int j=i+1; j<n; j++) {
                System.out.print("(" +current +" ," +arr[j] +")");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int arr[]={2,4,6,8,10};
        pairing(arr);
    }
    
}

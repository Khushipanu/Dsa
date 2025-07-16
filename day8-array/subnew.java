import java.util.*;

public class subnew {
    public static void subA(int arr[],int index){
        int n=arr.length;
        for(int i=index; i<n; i++) {
            int start=i;
            for(int j=i+1; j<n; j++) {
                for(int k=start; k<=j; k++) {
                    System.out.print(arr[k] +" ");
                }
                System.out.println();
                
            }
           break;
        }
    }
    public static void main(String args[]){
        int arr[]={2,4,6,8,10};
        subA(arr,1);
    }
    
}


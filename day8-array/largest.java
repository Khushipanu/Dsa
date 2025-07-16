import java.util.*;
public class largest {
    public static int getLargest(int arr[]){
        int largest=Integer.MIN_VALUE;     //IT MEANS WE HAVE LET that the value of integer is now minus infinity
        int smallest=Integer.MAX_VALUE;

        for(int i=0; i<arr.length;i++){
            if(arr[i]>largest){
                  largest=arr[i];
            }
            if(arr[i]<smallest){
                smallest=arr[i];
            }
        }
        System.out.print("smallest is :" +smallest);
        return largest;
    }
    public static void main(String args[]){
        int arr[]={1,2,4,8,3};
        System.out.print("largest value is: " +getLargest(arr));
    }

}

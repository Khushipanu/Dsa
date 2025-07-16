import java.util.*;
public class binary{

    public static void binarySearch(int n,int arr[],int key){
        int start=0;
        int end=n-1;    //notice minus 1
       
       
        while(start<=end){             //mandatory to keep it here as the value of mid is changing after each iteration
            int mid=(start+end)/2;
            if(arr[mid]==key){
                
                System.out.print("value " +key +"at index :" +mid);
                return;
            }
            else if(arr[mid]<key) {
                start=mid+1;
               
            }
            else{
                end=mid-1;
                
            }
        }
       
    }
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,7,8};
        binarySearch(7,arr,7);


    }
}
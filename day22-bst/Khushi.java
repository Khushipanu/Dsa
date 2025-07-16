import java.util.*;
public class Khushi {

    public static int[] smallestAndLargest(int arr[]){
        Arrays.sort(arr);
        int n=arr.length;
        int max=0;
        int min=0;
        for(int i=0;i<n;i++){
            if(arr[i]>arr[max]){
                max=i;
            }
            if(arr[i]<arr[min]){
                min=i;
            }
        }
        int ans[]={arr[min],arr[max]};
        return ans;
    }
    public static void printA(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
    }
    public static void main(String args[]){
        int arr[]={1,4,6,2,8,10};
       int []ans=smallestAndLargest(arr);
       printA(ans);
      
    }
    
}

    


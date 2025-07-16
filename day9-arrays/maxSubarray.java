import java.util.*;

public class maxSubarray {
    public static void maximum(int arr[]){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
      
        for(int i=0; i<n; i++) {
            int start=i;
            for(int j=i+1; j<n; j++) {
                int end=j;
                int currSum=0;
                for(int k=start; k<=end; k++){
                    currSum= currSum+ arr[k];
                    }
                    if(currSum>max){
                        max=currSum;
                    }
                    System.out.println("maz sum is:" +max);
                }   
            }
        }
    
    public static void main(String args[]){
        int arr[]={1,-2,3};
        maximum(arr);
    }
}


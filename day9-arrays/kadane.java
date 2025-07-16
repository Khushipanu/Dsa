import java.util.*;
public class kadane{
    public static void function(int arr[]){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int currSum=0;
        for(int i=0; i<n; i++) {
                currSum=currSum + arr[i];
                if(currSum<0){
                    currSum=0;;
                }
               max=Math.max(max,currSum);
            } 
            System.out.print("mas is: " +max);
        }
       
    
    public static void main(String args[]){
        int arr[]={2,-3,4,-1,-2,1,5,-3};
        function(arr);
    }
}


import java.util.*;

public class subArrayOpti {
    public static void maximum(int arr[]){
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int prefix[] =new int[n];
        prefix[0]= arr[0];
        for(int i=1; i<n; i++) {
            prefix[i]=prefix[i-1] +arr[i];
        }

        for(int i=0; i<n; i++){
            int start=i;
            for(int j=i; j<n; j++) {
                int end=j;
                int currSum=start==0? prefix[end] :prefix[end] - prefix[start-1];
                if(max<currSum){
                    max=currSum;
                }
            }
        }
        System.out.println("max sum is: " +max);
    
        }
    
    public static void main(String args[]){
        int arr[]={1,-2,3};
        maximum(arr);
    }
}


import java.util.*;
public class Suryansh {
    public static int[] ss(int arr[],int k){
        Arrays.sort(arr);
        int n=arr.length;
        int ans[]={arr[0],arr[n-(k+1)]};
        return ans;
    }
    public static void main(String args[]){
        int arr[]={1,4,6,2,8,10};
       int k=3;
       int []ans=ss(arr,k);
       System.out.println(ans[0]);
       System.out.println(ans[1]);
    }
    
}

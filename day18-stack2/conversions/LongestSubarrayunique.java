import java.util.*;
public class LongestSubarrayunique{
    public static void longestsubarrayunique(int arr[]){
        int n=arr.length;
        int lmax=0;
        int len=0;
        int k=0;
        int l=0;
       
        for(int i=0;i<n;i++){
            HashSet<Integer> set=new HashSet<>();
           
            for(int j=i;j<n;j++){

                if(set.contains(arr[j])){
                    break;
                }
                set.add(arr[j]);
                len=j-i+1;
                if(len>lmax){
                    lmax=len;
                    k=i;
                    l=j+1;           
            }
                }           
               
    }
    for(int i=k;i<l;i++){
        System.out.println(arr[i]);

    }   
}
    public static void main(String args[]){
        int arr[]={5,1,3,5,2,3,4,1};
       longestsubarrayunique(arr);

    }
}
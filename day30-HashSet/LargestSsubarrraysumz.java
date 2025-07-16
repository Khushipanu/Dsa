import java.util.*;
public class LargestSsubarrraysumz {
    public static int longestsubarray(int arr[]){
        HashMap<Integer,Integer> mp=new HashMap<>();
        int sum=0;
        int len=0;
        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
             if(mp.containsKey(sum)){
                len=Math.max(len,j-mp.get(sum));
             }else{
                mp.put(sum,j);
             }


        }
        return len;


    }
    public static void main(String args[]){
        int arr[]={15,-2,2,-8,1,7,10};
        System.out.println(longestsubarray(arr));
    }
    
}

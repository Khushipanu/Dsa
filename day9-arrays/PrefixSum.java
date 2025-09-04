import java.util.*;
public class PrefixSum {
    public static int subarray(int arr[],int k){
        int n=arr.length;
        int count=0;
        int prefixSum[]=new int[n];
        prefixSum[0]=arr[0];
        for(int i=1;i<n;i++){
            prefixSum[i]=prefixSum[i-1]+arr[i];
        }

        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int j=0;j<n;j++){
            if(prefixSum[j]==k) count++;

            int val=prefixSum[j]-k;
            if(mp.containsValue(val)){
                count+=mp.get(val);
            }
            mp.put(prefixSum[j],mp.getOrDefault(prefixSum[j],0)+1);

        }
        return count;
    }
    public static void main(String args[]){
        int arr[]={1,0,1,0,1};
        int k=2;
        System.out.println(subarray(arr,k));

    }
    
}

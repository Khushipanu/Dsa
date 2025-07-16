
import java.util.*;
public class Pairs {
    // public static int[] pair(int arr[],int k){
    //     int n=arr.length;
    //     for(int i=0;i<n;i++){
    //         for(int j=i+1;j<n;j++){
    //             if(arr[i]==arr[j]){
    //                if(i>j){
    //                 if(i-j<=k){
    //                     return new int[]{i,j};
    //                 }
    //                }else{
    //                 if(j-i<=k){
    //                     return new int[]{i,j};
    //                 }
    //                }

    //             }
    //         }
           
    //     }
    //      return new int[]{-1};
    // }
    //   public static int[] pair(int arr[],int k){
    //     int n=arr.length;
    //     for(int i=0;i<n;i++){
    //         for(int j=i+1;j<n;j++){
    //             if(arr[i]==arr[j]){
    //                if(Math.abs(i-j)<=k){
    //                  return new int[]{i,j};

    //                }

    //             }
    //         }
           
    //     }
    //      return new int[]{-1};
    // }
    public static int[] pair(int arr[],int k){
        HashMap<Integer,Integer> mp=new HashMap<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            if(mp.containsKey(arr[i])){
                int j=mp.get(arr[i]);
                if(Math.abs(j-i)<=k){
                    return new int[]{j,i};
                }
            }
            mp.put(arr[i],i);
        }
        return new int[]{-1};


    }

    public static void main(String args[]){
        int arr[]={1,2,3,2,4,3,1};
        int[] ans=pair(arr,3);
        for(int i=0;i<ans.length;i++){
            System.out.println(ans[i]);
        }

    }
    
}

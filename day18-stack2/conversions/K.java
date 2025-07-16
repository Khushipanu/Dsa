import java.util.*;
public class K {
    public static void longestsubarrayunique(int arr[]){
        int n=arr.length;
        int lmax=0;
        int len=0;
        int k=0;
        int l=0;
        int x=0;
        HashMap <Integer,Integer> mp=new HashMap<>();

        for(int i=0;i<n;i++){
            if(mp.containsKey(i)){
                break;
            }else{
                mp.put(arr[i],x++);
                
            }
            lmax=Math.max(x,lmax);
           
              
}
    }
    public static void main(String args[]){
        int arr[]={5,1,3,5,2,3,4,1};
       longestsubarrayunique(arr);

    }
    
}

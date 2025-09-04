public class UniqueWays {
    public static int coinChange(int arr[],int n,int sum){
        if(sum<0){
            return 0;
        }
        if(n<=0){
            return 0;
        }
        
        if(sum==0){
            return 1;
        }
        int take=coinChange(arr,n,sum-arr[n-1]);
        int notTake=coinChange(arr,n-1,sum);
        return take+notTake;

    }
    public static void main(String args[]){
        int arr[]={1,2,3};
        int n=arr.length;
        int ans=coinChange(arr,n,4);
        System.out.println(ans);

    }
    
}

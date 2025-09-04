public class MaxSumK{
    public static int maxSubarray(int arr[],int k){
        int n=arr.length;
        int i=0;
        int j=0;
        int sum=0;
        int ans=0;
        while(j<n){
            sum+=arr[j];
            if(j-i+1<k){
                j++;
            }else if(j-i+1==k){
                ans=Math.max(ans,sum);
                sum-=arr[i];
                i++;
                j++;
            }
        }
        return ans;
    }
    public static void main(String args[]){
        int arr[]={2,1,5,1,3,2};
        int k=3;
        int ans=maxSubarray(arr,k);
        System.out.println(ans);

    }


}
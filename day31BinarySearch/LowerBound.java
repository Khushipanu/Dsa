public class LowerBound{

    // public static int lowerbound(int arr[],int x){
    //     int n=arr.length;
    //     int l=0;
    //     int h=n-1;
    //     int ans=0;
    //     int mid=0;
    //     while(l<=h){
    //         mid=l+(h-l)/2;
    //         if(arr[mid]==x){
    //             ans=mid;
    //             while(arr[mid-1]==x){
    //                 mid=mid-1;
    //                 ans=mid;
    //             }
    //             return ans;
    //         }
    //         if(arr[mid]<x){
    //             l=mid+1;
    //         }
    //         else{
    //             h=mid-1;
    //         }
    //     }
    //     if(arr[mid]>x){
    //         ans=mid;
    //         return ans;
    //     }
    //     return -1;
    // }
    //  public static int lowerbound(int[] arr, int x) {
    //     int n = arr.length;
    //     int l = 0;
    //     int h = n; // Note: we go to n (not n-1)
        
    //     while (l < h) {
    //         int mid = l + (h - l) / 2;
    //         if (arr[mid] < x) {
    //             l = mid + 1;
    //         } else {
    //             h = mid;
    //         }
    //     }

    //     return l; // This is the index of the first element >= x
    // }
      public static int[] getFloorAndCeil(int[] nums, int x) {
       
        int n=nums.length;
        int l=0,h=n-1;
        int ceiling=-1,floor=-1;
        while(l<=h){
            //ceiling
            int mid=l+(h-l)/2;
            if(nums[mid]==x){
                 return new int [] {x,x};
            }
            else if(nums[mid]<x){
                floor=nums[mid];
                l=mid+1;
            }else{
                ceiling=nums[mid];
                h=mid-1;
            }
           

        }
         return new int [] {floor,ceiling};
        

       
    }
    public static int lowerbound(int arr[],int x){
        int n=arr.length;
        int l=0;
        int h=n-1;
        int ans=arr[n-1];
        while(l<=h){
            int mid=l+(h-l)/2;
            if(arr[mid]>=x){
                ans=mid;
                h=mid-1;
            }else{
                l=mid+1;
            }
            
        }
        return ans;


    }
    public static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
    public static void main(String args[]){
        int arr[]={1,2,2,3,4};
        int arr2[]={3,5,8,15,19};
   
        int nums[]={2,3,4,4,7,8,10};
        int ans[]=getFloorAndCeil(nums,5);
        print(ans);

    }
}
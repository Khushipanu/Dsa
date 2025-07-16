public class Lomisai {
    public static int found(int arr[],int k){
        int n=arr.length;
        int s=0;
        int e=n-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(arr[mid]==k){
                return mid;
            }else if(arr[mid]<k){
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return -1;

    }
    public static int lowerbound(int arr[],int k){
        int n=arr.length;
        int l=0;
        int h=arr.length-1;
        int ans=0;
        
        while(l<=h){
            int mid=l+(h-l)/2;
            if(arr[mid]>=k){
                h=mid-1;
                ans=mid;
            }else{
               l=mid+1;
                
            }
        }
        return n;

    }

    public static void main(String args[]){
        int arr[]={1,2,2,3,3,4,4,4,7};
        System.out.println(found(arr,2));
        System.out.println(lowerbound(arr,6));
    }

    
}

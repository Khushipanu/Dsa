public class Frequencyy {
    public static int lowerbound(int arr[],int k){
        int n=arr.length;
        int l=0;
        int h=n-1;
        int lans=-1;
        while(l<=h){
            int mid=l+(h-l)/2;
            if(arr[mid]==k){
                lans=mid;
                h=mid-1;
            }else if(arr[mid]<k){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        return lans;
         
    }
    public static int upperbound(int arr[],int k){
        int n=arr.length;
        int l=0;
        int h=n-1;
        int hans=-1;
        while(l<=h){
             int mid=l+(h-l)/2;
            if(arr[mid]==k){
                hans=mid;
                l=mid+1;
            }else if(arr[mid]<k){
                l=mid+1;
            }
            else{
                h=mid-1;
            }
        }
        return hans;
            
        }
        public static int frequency(int arr[],int k){
            int lb=lowerbound(arr,k); 
            if(lb==-1) return 0;
            int hb=upperbound(arr,k);
            if(hb==-1) return 0;
            int len=hb-lb+1;
            return len;
        }

    
    public static void main(String args[]){
        int arr[]={1,2,3,3,3,4,5,7,7,8};
        System.out.println(frequency(arr,3));
    }
}
    

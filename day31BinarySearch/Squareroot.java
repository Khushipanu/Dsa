public class Squareroot{
    // public static int squareRoot(int n){
    //     int ans=0;
    //     for(int i=0;i<=n;i++){
    //         int ch=i*i;
    //         if(ch<=n){
    //              ans=i;
    //             continue;
    //         }else{
    //             return ans;
    //         }
    //     }
    //     return -1;
    // }
    public static int squareRoot(int n){
        int s=1;
        int e=n;
        int ans=0;
        while(s<=e){
            int mid=s+(e-s)/2;
            if((mid*mid)==n){
                ans=mid;
               break;
             
            }
            if(mid*mid<n){
                s=mid+1;
                ans=mid;
            }else{
                e=mid-1;
            }
            
        }
        return ans;
    }
    public static void main(String args[]){
        int n=169;
        System.out.print(squareRoot(n));
    }
}
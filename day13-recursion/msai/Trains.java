public class Trains {
    public static int fun(int arr[],int n,int k){
        if(k==0) return 1;
        if(k<0) return 0;
        int ans=0;
        for(int i=0;i<arr.length;i++){
            ans=ans+fun(arr,n,k-arr[i]);
        }
        return ans;
    }
     public static int fun2(int n,int k){
        if(k==0) return 1;
        if(k<0) return 0;
        return fun2(n,k-1)+fun2(n,k-2)+fun2(n,k-3);
        
    }

    public static void main(String[] args) {

        System.out.println(fun2(3,3));

        
    }
    
}

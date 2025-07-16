public class Peak {
    // public static int peak(int arr[]){
    //     int n=arr.length;
    //     for(int i=0;i<n;i++){
    //         if(i==0){
    //             if(arr[i]>arr[i+1]){
    //                 return arr[i];
    //             }
    //         } 
    //          else if(i==n-1){
    //             if(arr[i]>arr[i-1]){
    //                 return arr[i];
    //             }
    //         }else {
    //         if(arr[i]>arr[i-1] && arr[i] >arr[i+1]){
    //             return arr[i];
    //         }

    //     }
    // }
    //     return -1;
    // }
    public static int peak(int arr[]){
        int n=arr.length;
        for(int i=1;i<n-1;i++){
            if(arr[0]>arr[1]){
                return arr[0];
            }
            
           
            if(arr[i]>arr[i-1] && arr[i] >arr[i+1]){
                return arr[i];
            }
            if(arr[n-1]>arr[n-2]){
                return arr[n-1];
            }

        
    }
        return -1;
    }
    public static void main(String args[]){
        int arr[]={7,11,9,4,3,1,10,8,4};
        System.out.println(peak(arr));
    
    }
    
}

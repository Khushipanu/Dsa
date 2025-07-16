public class ArrayDiagonalSum {
    public static int dsum(int arr[][]){
        int sum=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            //pd
            sum+=arr[i][i];
            //i+j==n-1
            int j=n-1-i;
            //sd
            // if(i!=j){
            //       sum+=arr[i][j];
            // }
             sum+=arr[i][j];
          

        }
        return sum;

    }
    public static void main(String args[]){
        int arr[][]={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        // int arr[][]={
        //     {1,1,1},{
        //         1,1,1
        //     },
        //     {1,1,1}
        // };
        System.out.println(dsum(arr));
    }
    
}

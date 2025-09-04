public class GeneratePermutation {
    public static void swap(int arr[],int s,int e){
       
            int temp=arr[s];
            arr[s]=arr[e];
            arr[e]=temp;
        
    }
    public static void generate(int arr[],int s,int e){
        if(s==e){
            for(int num:arr){
                System.out.print(num+" ");
            }
            System.out.println();
            
            return;
        }
        for(int i=s;i<=e;i++){
            swap(arr,s,i);
            generate(arr,s+1,e);
            swap(arr,i,s);  
        }

    }
    public static void main(String args[]){
        int arr[]={1,2,3};
        int n=arr.length;
        generate(arr,0,n-1);


    }
    
}

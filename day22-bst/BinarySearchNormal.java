public class BinarySearchNormal {
    public static int binarySearch(int arr[],int key){
        int n=arr.length;
        int start=0;
        int end=n-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(arr[mid]==key){
                System.out.println("found");
                return arr[mid];
            }
            else if(arr[mid]<key){
                start=mid+1;

            }
            else{
                end=start-1;
            }

        }
        return -1;

    }
    public static void main(String args[]){
        int arr[]={1,2,3,4,5,6,7};
        int res=binarySearch(arr,5);
        if(res!=1){
            System.out.println("found");

        }
        else{
            System.out.println("not found");
        }
    }
    
}

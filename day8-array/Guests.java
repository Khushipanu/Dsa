public class Guests {
    public static int maxGuests(int arr1[],int arr2[],int len){
        int guests=0;
        int maxG=0;
        for(int i=0;i<len;i++){
            guests+=arr1[i]-arr2[i];  //6
            if(guests>maxG){
                maxG=guests;
            }
        }
        return maxG;
    }
    public static void main(String args[]){
        int arr1[]={7,0,5,1,3};
        int arr2[]={1,2,1,3,4};
        System.out.println(maxGuests(arr1,arr2,arr1.length));
    }
    
}

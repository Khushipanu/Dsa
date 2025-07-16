import java.util.*;

public class search {
    public static int searching(int arr[],int k){
      
        
        for(int i=0 ;i<arr.length;i++) {
            if(arr[i]==k){
                
               return i;
            }
//you must be thinking that we should have added this not found in else part but reminding you , we are doing this in loop
        }
      return -1;
        }
       
    
    public static void main(String args[]){
        int arr[]= new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0 ;i<arr.length; i++){
         arr[i]=sc.nextInt();
        }
        int index= searching(arr,5);
        if(index==-1) {
            System.out.print(" not found" );
        }
        else{
            System.out.print("found at index " +index);
        }
      
    }
}
    


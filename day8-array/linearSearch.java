import java.util.*;

public class linearSearch {
    public static void search(int arr[],int k){
        boolean found=false;
        
        for(int i=0 ;i<arr.length;i++) {
            if(arr[i]==k){
                System.out.print("key is: " +arr[i]);
                found=true;
                break;
            }
//you must be thinking that we should have added this not found in else part but reminding you , we are doing this in loop
        }
        if(!found){
            System.out.print("no found key element");
        }
       
    }
    public static void main(String args[]){
        int arr[]= new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0 ;i<arr.length; i++){
         arr[i]=sc.nextInt();
        }
         search(arr,5);
    }
    
}

import java.util.*;

public class stingSearch {
    public static int searching(String arr[],String k){

        for(int i=0 ;i<arr.length;i++) {
            if(arr[i].equalsIgnoreCase(k)){
                
               return i;
            }

        }
      return -1;
        }
       
    
    public static void main(String args[]){
       String arr[]= new String[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0 ;i<arr.length; i++){
         arr[i]=sc.nextLine();
        }
        
        int index= searching(arr,"khushi");
        if(index==-1){
            System.out.print("not found");
        }
        else{
            System.out.print("found" +index);
        }

        
        }
       
    }

    


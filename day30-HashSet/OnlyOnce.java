import java.util.HashSet;

public class OnlyOnce {
    public static void onlyone(int arr[]){
        int n=arr.length;
        for(int i=0;i<n;i++){
            boolean twice=false;
            for(int j=0;j<n;j++){
                if(i==j) continue;
                if(arr[i]==arr[j]){
                    twice=true;
                    break;
                }
            }
            if(twice==false){
                System.out.println(arr[i]);

            }

        }

    }
      public static void main(String args[]){
        int nums[]={4,3,2,5,6,7,3,4,2,1};
        onlyone(nums);
        


    }

    
}

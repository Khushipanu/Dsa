public class j {

        public static void twoSum(int[] arr, int target) {
            int n=arr.length;
            for(int i=0;i<n;i++){

                for(int j=i+1;j<n;j++){

                    if(arr[i]+arr[j]==target){
                      System.out.println(i + " " + j );
                      System.out.println(j  + " hi");
                      
                    }
                   
                }
                
                System.out.println(i+" im in outer loop");
            }
            return;
            
        }
        public static void main(String[] args) {
            int arr[]={2,7,11,5};
            twoSum(arr,9);
            
            
        }
    }
    


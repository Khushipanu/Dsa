public class bin {
    public static void binaryConvert(int n){
        if(n==0){
            return;
        }
        binaryConvert(n/2);
        System.out.print(n%2);

      
    }
    public static void main(String args[]){
        binaryConvert(15);
      
    }
    
}

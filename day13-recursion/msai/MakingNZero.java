public class MakingNZero{
    public static int makingZero(int n){
        if(n==0) {
            return 1;
        }
        if(n<0) return 0;
        return makingZero(n-1)+ makingZero(n-3) + makingZero(n-5);
        
    }
    public static void main(String[] args) {
    System.out.println(makingZero(5));
        
    }
}
public class TwoPoN {
    public static int powerFind(int a,int b){
        if(b==0){
            return 1;
        }
        return a * powerFind(a,b-1);
    }
    public static void main(String args[]){
        System.out.println(powerFind(2,5));

    }
    
}

public class Friend {
    public static int friend(int n){
        if(n==1 || n==2){
            return n;
        }
        
        int single=friend(n-1);
        int pair=(n-1)*friend(n-2);

        int total=single + pair;
        return total;

    }
    public static void main(String args[]){
        System.out.println(friend(4));
        
    }
    
}

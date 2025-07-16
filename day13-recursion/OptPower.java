public class OptPower {
    public static int optimizedPower(int x,int n){
        if(n==0){
            return 1;
        }
        int halfPower=optimizedPower(x,n/2) * optimizedPower(x,n/2);
        if(n%2!=0){
            halfPower=x*halfPower;
        }
        return halfPower;
    }
    public static void main(String args[]){
       
        System.out.println(optimizedPower(2, 5));
    }
    
}

public class Fun {
    public static int fun(int n){
        if(n==0 || n==1) return 10;
        
        if(n==2) return -19;

        if(n%2==0 && n%3==0){
           return fun(n/6)-fun(n-1)+fun(n-3);

        }
        if(n%2==0){
            return fun(n/3) + fun(n-1)+fun(n-2 );
        }
            return fun(n-1);
        

    }
    public static void main(String args[]){
        int n=3;
        int res=fun(n);
        System.out.println(res);
    }
    
}

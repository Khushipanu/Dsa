public class FibSeries {
    public static void main(String[] args) {
        int n=10;
        int a=0,b=1;
        int nxt;
        System.out.println(a);
        System.out.println(b);
        for(int i=2;i<=n;i++){
            nxt=a+b;
            System.out.println(nxt);
            a=b;
            b=nxt;
               
        }
    }
    
}

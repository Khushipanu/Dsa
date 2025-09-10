public class Armstrong {
    public static void main(String[] args) {
        int n=153;
        int rem=0;
        int arm=0;
        int c=n;
        while(n!=0){
            rem=n%10;
            arm=arm + (rem*rem*rem);
            n=n/10;

        }
        if(c==arm){
            System.out.println("number is armstrong");
        }else{
            System.out.println("number is not armstrong");
        }
    }
    
}

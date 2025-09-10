public class Palindrome {
    public static void main(String[] args) {
        int n=343;
        int c=n;
        int rem=0;
        int rev=0;
        while(n!=0){
            rem=n%10;
            rev=(rev*10) +rem;
            n=n/10;
        }
        if(c==rev){
            System.out.println("yes palindrome");
        }else{
            System.out.println("not a palindrome");
        }

    }
    
}

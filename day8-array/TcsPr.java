public class TcsPr{
    //Problem Statement:Given a maximum of 100 digit numbers as input, find the difference between the sum of odd and even position digits
    //n=12435
    public static void main(String args[]){
        int n=12345;
        int ansOdd=0;
        int ansEven=0;
        while(n!=0){
            int rem=n%10;
            if(rem%2==0){
                ansEven+=rem;
            }else{
                ansOdd+=rem;
            }
            n=n/10;
        }
        int diff=Math.abs(ansOdd-ansEven);
        System.out.println(diff);

    }

}
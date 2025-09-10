public class PerfectNum {
    public static void main(String args[]){
        int n=24;
        int count=0;
        for(int i=1;i<n;i++){
            if(n%i==0 ){
                count+=i;
            }

        }
        if(count==n){
            System.out.println("number is perfect");
        }else{
            System.out.println("not");
        }
    }
    
}

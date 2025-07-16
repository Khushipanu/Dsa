import java.util.*; 
public class evenOddsum {
    public static void main(String args[]){
        System.out.print("enter n");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sumE=0;
        int sumO=0;
        for(int i=1; i<=n;i++) {
            if(i%2==0) {
                 sumE=sumE+i;
            }
            else{
                sumO=sumO + i;
            }
        }
            System.out.println("sum of even numbers is :" +sumE);
            System.out.println("sum of odd numbers is:" +sumO);
            
        
    }
    
    
}

public class Hack {
    public static boolean moneyMade(int n,int val){
        if(val==n){
            return true;
        }  
        if(val>n){
            return false;
        }
        return moneyMade(n,val*10) ||  moneyMade(n,val*20);  //false return krta hai to second part pe jaega

    }
    public static void main(String args[]){
        if(moneyMade(200,1)){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
       
    }
    
}

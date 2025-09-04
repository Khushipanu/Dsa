public class Tom{
    public static boolean possibleOrNot(int n,int k){
        if(n==k) return true;
        if(n>k) return false;
        return possibleOrNot(n*10,k)|| possibleOrNot(n*20,k);


    }
    public static void main(String args[]){
        if(possibleOrNot(1,200)){
            System.out.print("yes possible");
        }else{
            System.out.print("not possible");
        }
        
    }
}
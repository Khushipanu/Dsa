public class CoutingMaze {  // tc=> 2 ki power (n+m)
    public static int print(int sr,int sc,int er,int ec){
        if(sr>er || sc>ec) return 0; //paar chala gya
        if(sr==er && sc==ec){//ans aagya
            return 1;
        }
       
        //rightward
       int v1= print(sr,sc+1,er,ec);

        //downward
       int v2= print(sr+1,sc,er,ec);
       return v1+v2;
       

    }
    public static void main(String args[]){
       
       System.out.println(print(0,0,2,2));

    }
    
}

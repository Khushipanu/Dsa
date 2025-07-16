public class TwoPaths{
    public static void print(int sr,int sc,int er,int ec,String s,int [][]maze){
        if(sr>er || sc>ec) return; //paar chala gya
        if(sr==er && sc==ec){//ans aagya
            System.out.println(s);
            return;
        }
       
        //rightward
        print(sr,sc+1,er,ec,s+'R',maze);

        //downward
        print(sr+1,sc,er,ec,s+'D',maze);
       

    }
    public static void main(String args[]){
        int [][] maze={
            {1,0,1,1},
            {1,1,1,1},
            {1,1,0,1}
        };
        print(0,0,2,2,"",maze);

    }
}
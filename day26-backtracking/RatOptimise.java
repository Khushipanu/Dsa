public class RatOptimise {
        public static void main(String args[]){
        int rows=3;
        int cols=3;
        int [][] maze={
            {1,0,1},
            {1,1,1},
            {1,0,1}
           
        };
        
        print(0,0,rows-1,cols-1,"",maze);
    }
    public static void print(int sr,int sc,int er,int ec,String s,int [][]maze){
        if(sr<0 || sc<0|| sr>er || sc>ec){
            return;
        }
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        //block condition
        if(maze[sr][sc]==0) return;
        if(maze[sr][sc]==-1) return;
        //check lagao 
        maze[sr][sc]=-1;
        //go right
        print(sr,sc+1,er,ec,s+"R",maze);
        //down
        print(sr+1,sc,er,ec,s+"D",maze);
        //left
        print(sr,sc-1,er,ec,s+"L",maze); 
        //up
        print(sr-1,sc,er,ec,s+"U",maze);
        maze[sr][sc]=1;

    }
    
}

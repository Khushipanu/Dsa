public class OptimizedRatMaze {
    public static void print(int sr,int sc,int er,int ec,String s,int [][]maze){
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec){
            System.out.println(s);
            return;
        }
        if(maze[sr][sc]==0) return;  //already blocked
        if(maze[sr][sc]==-1) return;  //ispe ja chuke hai

        maze[sr][sc]=-1;
       
        //right
        print(sr,sc+1,er,ec,s+"R",maze);
        //down
        print(sr+1,sc,er,ec,s+"D",maze);
        //left
        print(sr,sc-1,er,ec,s+"L",maze);
        //up
        print(sr-1,sc,er,ec,s+"U",maze);

        //backtracking
        maze[sr][sc]=1;
    }
    public static void main(String args[]){
        int rows=3;
        int cols=4;
        int[][] maze={
            {1,0,1,1},
            {1,1,1,1},
            {1,1,0,1}
        };
        // boolean[][] isVisited=new boolean[rows][cols];
        print(0,0,rows-1,cols-1," ",maze);
    
}


    
}

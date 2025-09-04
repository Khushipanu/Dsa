public class MaxKnightsInBoard {
    static int maxKnights=-1; 
    public static boolean isSafe(char [][]board,int row,int col){
        int n=board.length;
        int i,j;
        i=row-2;
        j=col+1;
        if((i>=0 &&j<n) && board[i][j]=='K') return false;
        //tow up one left
        i=row-2;
        j=col-1;
        if((i>=0 &&j>=0) &&  board[i][j]=='K') return false;
        //two down one right
        i=row+2;
        j=col+1;
        if((i<n && j<n) &&  board[i][j]=='K') return false;
        //two down one left
        i=row+2;
        j=col-1;
        if((i<n && j>=0) &&  board[i][j]=='K') return false;

        //two right one up
        j=col+2;
        i=row-1;
        if((j<n && i>=0) &&  board[i][j]=='K') return false;

        //two right one down
        j=col+2;
        i=row+1;
        if((j<n && i<n) && board[i][j]=='K') return false;

        //two left one up
     
        j=col-2;
        i=row-1;
        if((j>=0 && i>=0) && board[i][j]=='K') return false;

        //two left one down
       
        j=col-2;
        i=row+1;
        if((j>=0 && i<n) && board[i][j]=='K') return false;
        return true;
    }
    public static  void nKnight(char[][] board,int row,int col,int num){
        int n=board.length;
        if(row==n){
            //max knights print krna hia kitne hai
            maxKnights=Math.max(maxKnights,num);
            return;
        }
        // if(row==n){ //base case
        //     for(int i=0;i<n;i++){
        //         for(int j=0;j<n;j++){
        //             System.out.print(board[i][j]);
        //         }
        //         System.out.println();
        //     }
        //     System.out.println();
        //     return; 

        // }
        else if(isSafe(board,row,col)){
            board[row][col]='K';
            if(col!=n-1) nKnight(board,row,col+1,num+1);
            else nKnight(board,row+1,0,num+1);
            board[row][col]='x';   //backtracking

        }
            if(col!=n-1) nKnight(board,row,col+1,num);
            else nKnight(board,row+1,0,num);
            

        
        

    }


    public static void main(String[] args) {
        int n=4;
        char [][]board=new char[n][n];
                for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='x';
            }
        }
        nKnight(board,0,0,0);
        System.out.println(maxKnights);

        
    }
    
}

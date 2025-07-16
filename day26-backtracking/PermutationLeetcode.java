public class PermutationLeetcode {
    public static void nQueens(char board[][],int row){
        if(row==board.length){
            printBoard(board);
            return;

        }
        //column loop
        for(int j=0;j<board.length;j++){
            if(isSafe(board,row,j)){
                board[row][j]='Q';
                nQueens(board,row+1);
                board[row][j]='X';   //backtracking

            }
           
        }

    }
    public static void printBoard(char board[][]){
        System.out.println("------chess board-------");
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j] +" ");
            }
            System.out.println();
        }
    }
    public static boolean isSafe(char[][] board,int row,int col){
        //check row
        for(int j=0;j<board.length;j++){
            if(board[row][j]=='Q'){
               return false;
            }
        }
        //check column
        for(int i=0;i<board.length;i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }
        //cross wale
        //check North east wale
        int i=row;
        int j=col;
        while(i>=0 &&j<board.length){
            if(board[i][j]=='Q') return false;
            i--;
            j++;
        }
        //check south east
        i=row;
        j=col;
        while(i<board.length&& j<board.length){
            if(board[i][j]=='Q') return false;
            i++;
            j++;
        }
        //check south west
        i=row;
        j=col;
        while(i<board.length&& j>=0){
            if(board[i][j]=='Q') return false;
            i++;
            j--;
        }
        //north west
        i=row;
        j=col;
        while(i>=0 && j>=0){
            if(board[i][j]=='Q') return false;
            i--;
            j--;
        }
        return true;


    }
    public static void main(String args[]){
        int n=4;
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='X';
            }
        }
        nQueens(board,0);
    }
    
}

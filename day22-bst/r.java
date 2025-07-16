public class r {
    public static void main(String args[]){
        int m=5,n=4;
        int mat[][]={
                      {1,2,3,4,5},
                      {6,7,8,9,1},
                      {3,2,5,4,6},
                      {7,8,9,1,2}  
                                  };

        for(int i=0;i<n;i++){
            if(i%2==0){
                for(int j=m-1;j>=0;j--){
                    System.out.print(mat[i][j]);
                }
                
            }
            else{
                for(int j=0;j<m;j++){
                    System.out.print(mat[i][j]);
                }
            }
        }
    }
    
}

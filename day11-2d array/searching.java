import java.util.*;

public class searching {
    public static boolean search(int mat[][],int key){
        for(int i=0; i<mat.length; i++){
            for(int j=0 ; j<mat[0].length; j++) {
                if(mat[i][j]==key) {
                    System.out.println("found at cell (" +i +"," +j);
                    return true;
                }
            }
        }
        System.out.print("key not found");
        return false;

    }

    public static void main(String args[]){
        int mat[][]= new int [3][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0; i<mat.length; i++){
            for(int j=0; j<mat[0].length; j++) {
                mat[i][j]=sc.nextInt();
            }
        }
        for(int i=0 ;i<mat.length; i++){
            for(int j=0 ; j<mat[0].length; j++){
                System.out.print(mat[i][j]);
            }
            System.out.println();
        }
        search(mat,5);

    }
    
}

public class TilingProblem {
    public static int tilingp(int n){ //2 * n (2 length ) (n width)  ------ breadth neeche ko kitna bhi ja skta hai
        //base
        if(n==0 || n==1){
            return 1; //kuch nhi krna bhi ek way hai
        }
        //horizontaly 2* 1 
        int horizTile=tilingp(n-1);

        //vertically 1*2
        int verticalTile=tilingp(n-2);

        //total ways
        int totalWays=horizTile + verticalTile;

        return totalWays;

    }
    public static void main(String args[]){
       System.out.println( tilingp(4));

    }

    
}

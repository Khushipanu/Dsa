public class Subsets {
    public static void findSubsets(String str,String ans,int idx){
        //base case
        if(idx==str.length()){
            System.out.println(ans);
            return;
        }

        // recursion/yes
        char curr=str.charAt(idx);
        findSubsets(str, ans+curr, idx+1);
        //recursion/no
        findSubsets(str, ans, idx+1);

    }
    public static void main(String args[]){
        String str="abc";
        findSubsets(str, " ", 0);

    }
    
}

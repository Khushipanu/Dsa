public class Permutation {    //tc=> n(n!) toooooooooo much
    public static void permutation(String str,String ans){
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            String left=str.substring(0, i);
            String right=str.substring(i+1);
            String res=left+right;
            permutation(res,ans+curr);
        }
    }
    public static void main(String args[]){
        String str="abc";
        permutation(str,"");
    }
    
}

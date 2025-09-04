public class Subsequences{
    public static void subsequences(String str,int curr,int n,String s){
        if(curr==n){
            System.out.println(str);
            return;
        }
        char ch=s.charAt(curr);
        subsequences(str,curr+1,n,s);
        subsequences(str+ch,curr+1,n,s);

    }
    public static void main(String args[]){
        String s="abc";
        int n=s.length();
        subsequences("",0,n,s); 

    }
}
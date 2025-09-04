public class Phonenumber {
        static String[] mapping = {
        "",     // 0
        "",     // 1
        "abc",  // 2
        "def",  // 3
        "ghi",  // 4
        "jkl",  // 5
        "mno",  // 6
        "pqrs", // 7
        "tuv",  // 8
        "wxyz"  // 9
    };


    public static void mobile(String str,int n,String ans,String res){
        if(n==str.length()){
            res+=ans;
            return;
        }
        char ch=str.charAt(n);
        for(int i=1;i<=str.length();i++){
            mobile(str,n+1,ans+=str.ch)
        }

    }
    public static void main(String args[]){
        

    }
    
}

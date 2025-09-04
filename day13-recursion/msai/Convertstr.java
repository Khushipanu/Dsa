public class Convertstr {
    public static String convert(String str){
        String ans="";
        if(str.length()==1 || str.length()==2 ){
            return str;
        }
        int n=str.length();
        int mid=n/2;
        ans+=str.charAt(mid);
        ans+=convert(str.substring(0,mid));
        ans+=convert(str.substring(mid+1));
        return ans;


    }
    public static String convert2(String str,int beg,int end){
        String ans="";
        if(beg==end) {
            ans+=str.charAt(beg);
            return ans;
        }
        if(beg>end) return ans;
        int mid=(beg+end)/2;
        ans+=str.charAt(mid);
        ans+=convert2(str,beg,mid-1);
        ans+=convert2(str,mid+1,end);
        return ans;
        


    }
    public static void main(String[] args) {
        String str="abcdefghijk";
        String result=convert(str);
        String ans=convert2(str,0,str.length()-1);
        System.out.println(result);
        System.out.println(ans);


    }
    
}

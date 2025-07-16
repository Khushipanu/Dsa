import java.util.*;
public class ReverseString {
    public static void reverseString(String str){
        Stack<Character> st=new Stack<>();
        int idx=0;
        while(idx<str.length()){
            st.push(str.charAt(idx));
            idx++;
        }
        StringBuilder res=new StringBuilder("");
        while(!st.isEmpty()){
            char curr=st.pop();
            res.append(curr);
        }
        str=res.toString();
        System.out.println(str);

    }
    public static void main(String args[]){
        String str="abc";
        reverseString(str);

    }
    
}

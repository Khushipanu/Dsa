import java.util.*;
public class Reversing {
    public static void reverse(String str){
        Stack<Character> st=new Stack<>();
        int idx=0;
        while(idx<str.length()){
            char ch=str.charAt(idx);
            st.push(ch);
            idx++;
        }
        StringBuilder sb=new StringBuilder("");
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        str.toString();
        System.out.println(str);
    }
    public static void main(String args[]){
        
    }
    
}

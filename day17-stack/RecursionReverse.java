import java.util.*;
//without extra space
public class RecursionReverse {
    public static void reverse(Stack<Integer> st){
        if(st.isEmpty()){
            return;
        }
        int top=st.pop();
        reverse(st);
        pushAtBottom(st,top);


    }
    public static void pushAtBottom(Stack<Integer> st,int data){
        if(st.isEmpty()){
            st.push(data);
            return;
        }
        int top=st.pop();
        pushAtBottom(st,data);
        st.push(top);
    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        for(int i=1;i<=3;i++){
            st.push(i);
        }
        System.out.println(st);
        reverse(st);
        System.out.println(st);
        
    }


    
}

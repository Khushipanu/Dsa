import java.util.*;
public class basic {
    public static void main(String[] args) {
        //int arr[]= new int[7];
        // ArrayList<Integer> list1=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        st.push(1);
        st.push(3);
        st.push(55);
        st.push(65);
        //peek
        System.out.println(st.peek());
        st.pop();
        System.out.println(st);
        System.out.println("size is:" +st.size());
        while(st.size()-1>0){
            st.pop();
        }
        System.out.println(st.peek());


    }

    
}

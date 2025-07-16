import java.util.*;
public class ReverseFirstK{
    public static void main(String args[]){
        Queue<Integer> q=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        int k=3;
        for(int i=0;i<3;i++){
            st.push(q.remove());
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        for(int i=0;i<2;i++){ //this one 
            int x=q.remove();
            q.add(x);
        }
        System.out.println(q);
}
}
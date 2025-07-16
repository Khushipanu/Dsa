import java.util.*;
public class InterleaveFirst {
    public static void main(String args[]){
        Queue<Integer> q=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);

        int n=q.size();
        System.out.println(q); //q->8
       for(int i=1;i<=(n/2);i++){
        st.push(q.remove());
       }
       //q-> 5 6 7 8 
       //st-> 1 2 3 4
       while(st.size()>0){
        q.add(st.pop());
       }
       
       //1-> 5 6 7 8 4 3 2 1
       for(int i=1;i<=(n/2);i++){
        st.push(q.remove());
       }
       while(!st.isEmpty()){
         // one by one, pehle stack se fir queue se 
         q.add(st.pop());
         q.add(q.remove());
       }
       
       //reverse
       while(!q.isEmpty()){
        st.push(q.remove());
       }
       while(st.size()>0){
        q.add(st.pop());
       }
       System.out.println(q);

    }
    
}

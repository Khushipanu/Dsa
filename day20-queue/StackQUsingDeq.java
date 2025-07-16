import java.util.*;
public class StackQUsingDeq {
    static class Stack{
        Deque<Integer> deque=new LinkedList<>();
        public void push(int data){
            deque.addLast(data);
        }
        public int pop(){
            return deque.removeLast();
        }
        public int peek(){
            return deque.getLast();
        }
        
    }
    public static void main(String args[]){
        Stack  st=new Stack();
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
        st.pop();
        System.out.println(st.peek());
        

       
        

    }
    
}

import java.util.*;
public class QueueUsingDeq {
    static class queue{
        Deque<Integer> dq=new LinkedList<>();
        public void push(int data){
            dq.addLast(data);
        }
        public int pop(){
            return dq.removeFirst();
        }
        public int peek(){
            return dq.getFirst();
        }

    }
    public static void main(String args[]){
        queue q=new queue();
        q.push(4);
        q.push(5);
        q.push(7);
        q.push(8);
        System.out.println(q.peek());

    }
    
}

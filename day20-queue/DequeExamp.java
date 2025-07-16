import java.util.*;
public class DequeExamp {
    public static void main(String args[]){
        Deque <Integer> dq=new LinkedList<>();
        dq.addFirst(1);
        dq.addFirst(2);
        dq.addLast(5);
        System.out.println(dq);
        dq.removeFirst();
        System.out.println(dq.getFirst());
    }
    
}

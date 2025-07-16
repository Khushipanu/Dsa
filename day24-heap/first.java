import java.util.*;

public class first {
    public static void main(String[] args) {
        // Create a PriorityQueue (min-heap by default)
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        
        // Adding elements to the priority queue
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(7);
        
        // Loop to print and remove elements until the priority queue is empty
        while (!pq.isEmpty()) {
            // Print the top element (smallest element in min-heap)
            System.out.println(pq.peek());
            
            // Remove the top element
            pq.remove();
        }
    }
}

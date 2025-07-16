import java.util.*;

public class ChatgptprintHeap
 {
    public static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        // Add element to the heap
        public void add(int data) {
            // Add at last index
            arr.add(data);
            int x = arr.size() - 1;
            int par = (x - 1) / 2;

            // Heapify-up: Maintain the heap property
            while (x > 0 && arr.get(x) < arr.get(par)) {  // log(n)
                // Swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);
                // Move to the parent's index
                x = par;
                par = (x - 1) / 2;
            }
        }

        // Peek at the root element (minimum in a min-heap)
        public int peek() {
            if (arr.size() > 0) {
                return arr.get(0); // Root of the heap
            }
            return -1; // Return -1 if heap is empty
        }

        // Print the heap (ArrayList format)
        public void printHeap() {
            System.out.println(arr);
        }
    }

    public static void main(String[] args) {
        // Create a new Heap object
        Heap heap = new Heap();

        // Add elements to the heap
        heap.add(10);
        heap.add(20);
        heap.add(5);
        heap.add(1);
        heap.add(30);

        // Print the heap after inserting elements
        System.out.println("Heap after adding elements:");
        heap.printHeap();  // Shows the elements in the heap
        
        // Print the root element (minimum element in the heap)
        System.out.println("Root element (minimum): " + heap.peek());
    }
}

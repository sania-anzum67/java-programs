package Queue;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        // Min-Heap by default
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Adding elements
        pq.add(50);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(30);

        System.out.println("Priority Queue (Min-Heap): " + pq);

        // Peek (highest priority = smallest element here)
        System.out.println("Peek (highest priority): " + pq.peek());

        // Remove elements based on priority
        while (!pq.isEmpty()) {
            System.out.println("Removed: " + pq.poll());
        }
    }
}

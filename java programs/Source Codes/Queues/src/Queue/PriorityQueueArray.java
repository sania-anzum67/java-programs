package Queue;

class PriorityQueueArray {
    private int maxSize;
    private int[] queueArray;
    private int nItems;

    public PriorityQueueArray(int size) {
        maxSize = size;
        queueArray = new int[maxSize];
        nItems = 0;
    }

    // Insert element into queue
    public void insert(int value) {
        if (nItems == 0) {
            queueArray[nItems++] = value;
        } else {
            int j;
            for (j = nItems - 1; j >= 0; j--) {
                if (value > queueArray[j]) {  // larger value = lower priority
                    queueArray[j + 1] = queueArray[j];
                } else {
                    break;
                }
            }
            queueArray[j + 1] = value;
            nItems++;
        }
    }

    // Remove element with highest priority (smallest number)
    public int remove() {
        return queueArray[--nItems];
    }

    // Peek at min element
    public int peekMin() {
        return queueArray[nItems - 1];
    }

    public boolean isEmpty() {
        return nItems == 0;
    }

    public boolean isFull() {
        return nItems == maxSize;
    }
}

public class PriorityQueueManual {
    public static void main(String[] args) {
        PriorityQueueArray pq = new PriorityQueueArray(5);

        pq.insert(30);
        pq.insert(50);
        pq.insert(10);
        pq.insert(40);
        pq.insert(20);

        System.out.println("Peek Min (highest priority): " + pq.peekMin());

        while (!pq.isEmpty()) {
            System.out.println("Removed: " + pq.remove());
        }
    }
}

package Queue;

import java.util.Scanner;

public class DequeArray {
    private int[] deque;
    private int front, rear, size, capacity;

    // Constructor
    public DequeArray(int capacity) {
        this.capacity = capacity;
        this.deque = new int[capacity];
        this.front = -1;
        this.rear = 0;
        this.size = 0;
    }

    // Check if full
    private boolean isFull() {
        return (size == capacity);
    }

    // Check if empty
    private boolean isEmpty() {
        return (size == 0);
    }

    // Insert at front
    public void insertFront(int value) {
        if (isFull()) {
            System.out.println("Deque Overflow at front!");
            return;
        }
        if (front == -1) { // first element
            front = 0;
            rear = 0;
        } else if (front == 0) {
            front = capacity - 1;
        } else {
            front--;
        }
        deque[front] = value;
        size++;
        System.out.println(value + " inserted at front");
    }

    // Insert at rear
    public void insertRear(int value) {
        if (isFull()) {
            System.out.println("Deque Overflow at rear!");
            return;
        }
        if (front == -1) { // first element
            front = 0;
            rear = 0;
        } else if (rear == capacity - 1) {
            rear = 0;
        } else {
            rear++;
        }
        deque[rear] = value;
        size++;
        System.out.println(value + " inserted at rear");
    }

    // Delete at front
    public void deleteFront() {
        if (isEmpty()) {
            System.out.println("Deque Underflow at front!");
            return;
        }
        System.out.println("Deleted from front: " + deque[front]);
        if (front == rear) { // only one element
            front = -1;
            rear = -1;
        } else if (front == capacity - 1) {
            front = 0;
        } else {
            front++;
        }
        size--;
    }

    // Delete at rear
    public void deleteRear() {
        if (isEmpty()) {
            System.out.println("Deque Underflow at rear!");
            return;
        }
        System.out.println("Deleted from rear: " + deque[rear]);
        if (front == rear) { // only one element
            front = -1;
            rear = -1;
        } else if (rear == 0) {
            rear = capacity - 1;
        } else {
            rear--;
        }
        size--;
    }

    // Get front element
    public void getFront() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
        } else {
            System.out.println("Front element: " + deque[front]);
        }
    }

    // Get rear element
    public void getRear() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
        } else {
            System.out.println("Rear element: " + deque[rear]);
        }
    }

    // Display
    public void display() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return;
        }
        System.out.print("Deque (front → rear): ");
        int i = front;
        while (true) {
            System.out.print(deque[i] + " ");
            if (i == rear)
                break;
            i = (i + 1) % capacity;
        }
        System.out.println();
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter capacity of Deque: ");
        int capacity = sc.nextInt();
        DequeArray dq = new DequeArray(capacity);

        int choice;
        do {
            System.out.println("\n--- DEQUE MENU ---");
            System.out.println("1. Insert Front");
            System.out.println("2. Insert Rear");
            System.out.println("3. Delete Front");
            System.out.println("4. Delete Rear");
            System.out.println("5. Get Front");
            System.out.println("6. Get Rear");
            System.out.println("7. Display");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert at front: ");
                    dq.insertFront(sc.nextInt());
                    break;
                case 2:
                    System.out.print("Enter value to insert at rear: ");
                    dq.insertRear(sc.nextInt());
                    break;
                case 3:
                    dq.deleteFront();
                    break;
                case 4:
                    dq.deleteRear();
                    break;
                case 5:
                    dq.getFront();
                    break;
                case 6:
                    dq.getRear();
                    break;
                case 7:
                    dq.display();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 8);

        sc.close();
    }
}

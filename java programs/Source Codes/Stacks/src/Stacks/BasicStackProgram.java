package Stacks;

import java.util.Scanner;

public class BasicStackProgram {
    
    // Inner class StackArray
    public static class StackArray {
        private int maxSize;
        private int[] stackArray;
        private int top;

        // Constructor
        public StackArray(int size) {
            maxSize = size;
            stackArray = new int[maxSize];
            top = -1;
        }

        // Push method
        public void push(int value) {
            if (top == maxSize - 1) {
                System.out.println("Stack Overflow: Cannot insert " + value);
            } else {
                stackArray[++top] = value;
                System.out.println(value + " pushed to stack");
            }
        }

        // Pop method
        public void pop() {
            if (top == -1) {
                System.out.println("Stack Underflow: Cannot pop");
            } else {
                System.out.println("Popped: " + stackArray[top--]);
            }
        }

        // Peek method
        public void peek() {
            if (top == -1) {
                System.out.println("Stack is empty");
            } else {
                System.out.println("Top element: " + stackArray[top]);
            }
        }

        // Display stack
        public void display() {
            if (top == -1) {
                System.out.println("Stack is empty");
            } else {
                System.out.print("Stack (top to bottom): ");
                for (int i = top; i >= 0; i--) {
                    System.out.print(stackArray[i] + " ");
                }
                System.out.println();
            }
        }

        // Get size
        public int getSize() {
            return top + 1;
        }
    }

    // Main method with menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of stack: ");
        int size = sc.nextInt();
        StackArray stack = new StackArray(size);

        int choice;
        do {
            System.out.println("\n--- STACK MENU ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Size of Stack");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int value = sc.nextInt();
                    stack.push(value);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.peek();
                    break;
                case 4:
                    stack.display();
                    break;
                case 5:
                    System.out.println("Current stack size: " + stack.getSize());
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}

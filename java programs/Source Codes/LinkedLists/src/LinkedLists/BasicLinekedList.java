package LinkedLists;

import java.util.*;

public class BasicLinekedList {
    Node head = null;
    private int size;

    BasicLinekedList() {
        this.size = 0;
    }

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // add first
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add last
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    // add at middle (position starts from 1)
    public void addMiddle(int data, int pos) {
        if (pos == 1) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node currNode = head;

        for (int i = 1; i < pos - 1 && currNode != null; i++) {
            currNode = currNode.next;
        }

        if (currNode == null) {
            System.out.println("Invalid position!");
            return;
        }

        newNode.next = currNode.next;
        currNode.next = newNode;
    }

    // delete first
    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        System.out.println("Deleted successfully: " + head.data);
        size--;
        head = head.next;
    }

    // delete last
    public void deleteLast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        size--;
        if (head.next == null) {
            System.out.println("Deleted successfully: " + head.data);
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;

        while (lastNode.next != null) {
            secondLast = secondLast.next;
            lastNode = lastNode.next;
        }
        System.out.println("Deleted successfully: " + lastNode.data);
        secondLast.next = null;
    }

    // delete at given position
    public void deleteAtAnyPosition(int pos) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (pos == 1) {
            deleteFirst();
            return;
        }

        Node currNode = head;
        for (int i = 1; i < pos - 1 && currNode != null; i++) {
            currNode = currNode.next;
        }

        if (currNode == null || currNode.next == null) {
            System.out.println("Invalid position!");
            return;
        }

        System.out.println("Deleted successfully: " + currNode.next.data);
        size--;
        currNode.next = currNode.next.next;
    }

    // print list
    public void PrintList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    public int getSize() {
        return size;
    }

    // main menu-driven program
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        BasicLinekedList list = new BasicLinekedList();

        int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Insertion at starting");
            System.out.println("2. Insertion at ending");
            System.out.println("3. Insertion at middle");
            System.out.println("4. Deletion at starting");
            System.out.println("5. Deletion at ending");
            System.out.println("6. Deletion at middle");
            System.out.println("7. Display List");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a node to insert at start: ");
                    int first = sc.nextInt();
                    list.addFirst(first);
                    list.PrintList();
                    break;
                case 2:
                    System.out.print("Enter a node to insert at end: ");
                    int last = sc.nextInt();
                    list.addLast(last);
                    list.PrintList();
                    break;
                case 3:
                    System.out.print("Enter position to insert at: ");
                    int pos = sc.nextInt();
                    System.out.print("Enter a node to insert: ");
                    int middle = sc.nextInt();
                    list.addMiddle(middle, pos);
                    list.PrintList();
                    break;
                case 4:
                    list.deleteFirst();
                    list.PrintList();
                    break;
                case 5:
                    list.deleteLast();
                    list.PrintList();
                    break;
                case 6:
                    System.out.print("Enter position to delete: ");
                    int dpos = sc.nextInt();
                    list.deleteAtAnyPosition(dpos);
                    list.PrintList();
                    break;
                case 7:
                    list.PrintList();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        } while (choice != 8);

        sc.close();
    }
}

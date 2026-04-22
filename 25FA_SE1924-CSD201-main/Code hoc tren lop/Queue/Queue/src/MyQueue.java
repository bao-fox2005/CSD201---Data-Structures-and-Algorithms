
import java.util.*;

class MyQueue {

    Node head, tail;

    public MyQueue() {
        this.head = this.tail = null;
    }

    // Method to add an key to the queue.
    void enqueue(int key) {

        Node newNode = new Node(key);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

    }

    // Method to remove an key from queue.
    void dequeue() {

        if (isEmpty()) {
            return;
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
        }
    }

    public void load() // insert at the beginning
    {
        this.enqueue(10);
        this.enqueue(14);
        this.enqueue(7);
        this.enqueue(7);
        this.enqueue(3);
        this.enqueue(2);
        this.enqueue(15);
        this.enqueue(9);
    }

    // Utility function to check if the stack is empty or
    // not
    public boolean isEmpty() {
        return head == null;
    }

    // Utility function to return top element in a stack
    public int front() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return head.info;
    }

    public void display() {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.info + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    void enqueueWithPriority(int key, int priority_level) {
         Node newNode = new Node(key);
        if (priority_level <= 0) {
            // VIP: chen đầu
            if (isEmpty()) {
                head = tail = newNode;
            } else {
                newNode.next = head;
                head = newNode;
            }
        } else {
            // Thường: vào cuối
            if (isEmpty()) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
    }

}


import java.util.*;
import java.io.*;

public class MyList {

    Node head;

    MyList() {
        this.head = null;
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public void clear() {
        this.head = null;
    }

    void traverse() {
        Node p = head;
        while (p != null) {
            System.out.print(p.info);
            System.out.print("   ");
            p = p.next;
        }
    }

    void loadData(int k) {
        for (int i = 0; i < k; i++) {
            Random generator = new Random();
            int number = generator.nextInt(1000) + 1;
            addFirst(number);
        }
    }

    void addFirst(int n) {
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Node newNode = new Node(n);
        if (isEmpty()) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
    }

    void addLast(int n) {
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Node newNode = new Node(n);
        if (isEmpty()) {
            head = newNode;
            return;
        }

        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        curr.next = newNode;
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
    }

    void f1() {
        System.out.print("Linked list:   ");
        this.traverse();
    }

    // f2: ham addLast ==> du lieu nhap tu ban phim
    void f2() {
        System.out.print("Before:   ");
        this.traverse();
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Scanner x = new Scanner(System.in);
        int input = x.nextInt();

        addLast(input);

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        System.out.print("After:    ");
        this.traverse();
    }

    // f3: ham addPos ==> them node vao vi tri thu k, trong do node moi va chi so k duoc nhap tu ban phim
    void f3() {
        System.out.print("Before:   ");
        this.traverse();
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Scanner x = new Scanner(System.in);
        System.out.println("");
        System.out.print("Vi tri thu: ");
        int k = x.nextInt();

        System.out.print("Du lieu moi: ");
        int input = x.nextInt();
        Node newNode = new Node(input);

        if (k < 0) {
            return;
        }

        if (k == 0) {
            addFirst(input);
            return;
        }

        Node prev = head;
        for (int i = 0; i < k - 1; i++) {
            if (prev == null) {   // danh sách ngắn hơn k
                return;
            }
            prev = prev.next;
        }

        Node nxt = prev.next;
        prev.next = newNode;
        newNode.next = nxt;

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        System.out.print("After:    ");
        this.traverse();
    }

    // f4: removeFirst
    void f4() {
        System.out.print("Before:   ");
        this.traverse();
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        if (isEmpty()) {
            return;
        }

        head = head.next;
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        System.out.print("After:    ");
        this.traverse();
    }

    // f5: removeLast
    void f5() throws Exception {
        System.out.print("Before:   ");
        this.traverse();
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        if (isEmpty()) {
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }
        
        Node curr = head;
        while (curr.next.next != null) {
            curr = curr.next;
        }

        curr.next = null;

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        System.out.print("After:    ");
        this.traverse();
    }
}

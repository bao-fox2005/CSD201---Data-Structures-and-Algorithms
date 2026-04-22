
import java.util.*;
import java.io.*;

public class MyList {

    Node head, tail;
    int size;

    MyList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void clear() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    void ftraverseFW(RandomAccessFile f) throws Exception {
        Node p = head;
        while (p != null) {
            f.writeBytes(p.info.ID + "-" + p.info.name + "-" + p.info.price + "     "); // write data in the node p to the file f
            p = p.next;
        }

        f.writeBytes("\r\n");
    }

    void ftraverseBW(RandomAccessFile f) throws Exception {
        Node p = tail;
        while (p != null) {
            f.writeBytes(p.info.ID + "-" + p.info.name + "-" + p.info.price + "     "); // write data in the node p to the file f
            p = p.pre;
        }

        f.writeBytes("\r\n");
    }

    void loadData(int k) {
        String[] a = Lib.readLineToStrArray("data.txt", k);
        String[] b = Lib.readLineToStrArray("data.txt", k + 1);
        String[] c = Lib.readLineToStrArray("data.txt", k + 2);
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int x = Integer.parseInt(a[i]);
            int y = Integer.parseInt(c[i]);
            addLast(x, b[i], y);
        }
    }

    void addLast(int id, String name, int price) {
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------
        Phone data = new Phone(id, name, price);
        Node tmp_Node = new Node(data);

        if (head == null) {
            head = tail = tmp_Node;
        } else {
            tail.next = tmp_Node;
            tmp_Node.pre = tail;
            tail = tmp_Node;
        }
        size++;

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
    }

    // f1: ham nay se goi ham addLast nhieu lan
    void f1() throws Exception {
        clear();
        loadData(0);
        String fname = "f1.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverseFW(f);
        ftraverseBW(f);
        f.close();
    }

    // f2: ham addFirst ==> du lieu nhap tu ban phim
    void f2() throws Exception {
        clear();
        loadData(0);
        String fname = "f2.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverseFW(f);
        ftraverseBW(f);
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Scanner sca = new Scanner(System.in);

        System.out.println("Enter new ID: ");
        int newId = sca.nextInt();
        sca.nextLine();

        System.out.println("Enter new Name: ");
        String newName = sca.nextLine();

        System.out.println("Enter new Price: ");
        int newPrice = sca.nextInt();

        Phone newPhone = new Phone(newId, newName, newPrice);

        Node newNode = new Node(newPhone);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.pre = newNode;
            head = newNode;
        }
        size++;
        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverseFW(f);
        ftraverseBW(f);
        f.close();
    }

    // f3: ham deleteThirdNode ==> xoa node thu ba cua list
    void f3() throws Exception {
        clear();
        loadData(0);
        String fname = "f3.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverseFW(f);
        ftraverseBW(f);
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        if (size >= 3) {
            Node third = head.next.next;
            Node second = third.pre;
            Node fourth = third.next;

            second.next = fourth;
            if (fourth != null) {
                fourth.pre = second;
            } else {
                tail = second;
            }

            size--;

        }

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverseFW(f);
        ftraverseBW(f);
        f.close();
    }

    // f4: remove the all Phone 'I'
    void f4() throws Exception {
        clear();
        loadData(0);
        String fname = "f4.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverseFW(f);
        ftraverseBW(f);
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Node curr = head;

        while (curr != null) {
            Node nextCur = curr.next; // giữ trước khi cắt
            if (curr.info.name != null) {
                String i = curr.info.name.toLowerCase();
                
                if (i.contains("i")) {
                    Node a = curr.pre;
                    Node b = curr.next;
                    if (a != null) {
                        a.next = b;
                    } else {
                        head = b;
                    }
                    
                    if (b != null) {
                        b.pre = a;
                    } else {
                        tail = a;
                    }
                    
                    size--;
                }
            }
              curr = nextCur;
        }

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverseFW(f);
        ftraverseBW(f);
        f.close();
    }

    // f5: add a new Phone to the possition "before the last node"
    // (only add if the list does not contain the ID of the new Phone).
    // This also means that: (1) you should check the ID of the new Phone exist in the list
    // or not; (2) if it does not exist, you write your code to add it to the list.
    void f5() throws Exception {
        clear();
        loadData(0);
        String fname = "f5.txt";
        File g123 = new File(fname);
        if (g123.exists()) {
            g123.delete();
        }
        RandomAccessFile f = new RandomAccessFile(fname, "rw");
        ftraverseFW(f);
        ftraverseBW(f);
        //------------------------------------------------------------------------------------
        //------ Start your code here---------------------------------------------------------

        Scanner sca = new Scanner(System.in);

        System.out.println("Enter new ID: ");
        int newId = sca.nextInt();
        sca.nextLine();

        System.out.println("Enter new Name: ");
        String newName = sca.nextLine();

        System.out.println("Enter new Price: ");
        int newPrice = sca.nextInt();
        boolean exists = false;

        for (Node p = head; p != null; p = p.next) {
            if (p.info.ID == newId) {
                exists = true;
            }
        }

        if (!exists) {
            Phone newPhone = new Phone(newId, newName, newPrice);
            Node x = new Node(newPhone);

            if (isEmpty()) {
                head = tail = x;
            } else if (size == 1) {
                x.next = head;
                head.pre = x;
                head = x;
            } else {
                Node beforeLastNode = tail.pre;

                beforeLastNode.next = x;
                x.pre = beforeLastNode;

                x.next = tail;
                tail.pre = x;
            }

            size++;
        }

        //------ End your code here-----------------------------------------------------------
        //------------------------------------------------------------------------------------
        ftraverseFW(f);
        ftraverseBW(f);
        f.close();
    }

}

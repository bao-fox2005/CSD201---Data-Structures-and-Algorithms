
public class MyStack {

    private SNode top; // đỉnh stack
    private int size;  // số phần tử

    public MyStack() {
        top = null;
        size = 0;
    }

    // Trả true nếu rỗng
    public boolean isEmpty() {
        return top == null;
    }

    // Số phần tử
    public int size() {
        return size;
    }

    // Xóa sạch
    public void clear() {
        top = null;
        size = 0;
    }

    // Thêm vào đỉnh (O(1))
    public void push(Bike x) {
        SNode p = new SNode(x);
        p.next = top;
        top = p;
        size = size + 1;
    }

    // Lấy phần tử ở đỉnh nhưng không pop (O(1))
    public Bike peek() {
        if (isEmpty()) {
            return null;
        }
        return top.info;
    }

    // Lấy ra và xóa phần tử ở đỉnh (O(1))
    public Bike pop() {
        if (isEmpty()) {
            return null;
        }
        SNode p = top;
        top = top.next;
        p.next = null;
        size = size - 1;
        return p.info;
    }

    // In từ đỉnh xuống đáy (để debug)
    public void printTopDown() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        SNode cur = top;
        int idx = size - 1; // đỉnh coi như index lớn nhất
        while (cur != null) {
            System.out.println("[" + idx + "] " + cur.info);
            cur = cur.next;
            idx = idx - 1;
        }
    }
}

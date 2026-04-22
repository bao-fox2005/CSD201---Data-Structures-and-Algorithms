public class MyQueue {
    private QNode front;     // đầu hàng (ra)
    private QNode rear;      // cuối hàng (vào)
    private int size;        // số phần tử hiện tại
    private Integer capacity; // null = không giới hạn

    // ===== Khởi tạo =====
    public MyQueue() {
        front = null;
        rear = null;
        size = 0;
        capacity = null;
    }

    public MyQueue(int maxCapacity) {
        front = null;
        rear = null;
        size = 0;
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        capacity = maxCapacity;
    }

    // ===== Trạng thái =====
    public boolean isEmpty() { return front == null; }
    public int size() { return size; }
    public boolean isFull() {
        if (capacity == null) return false;
        return size == capacity.intValue();
    }
    public Integer getCapacity() { return capacity; }

    // ===== Xóa sạch =====
    public void clear() {
        front = null;
        rear = null;
        size = 0;
    }

    // ===== Enqueue / Dequeue / Peek =====
    // Thêm vào cuối (rear). true nếu thành công, false nếu full.
    public boolean enqueue(Bike x) {
        if (x == null) return false;
        if (isFull()) return false;

        QNode p = new QNode(x);
        if (isEmpty()) {
            front = p;
            rear = p;
        } else {
            rear.next = p;
            rear = p;
        }
        size = size + 1;
        return true;
    }

    // Lấy và xóa ở đầu (front)
    public Bike dequeue() {
        if (isEmpty()) return null;
        QNode p = front;
        front = front.next;
        p.next = null;
        size = size - 1;
        if (size == 0) {
            rear = null;
        }
        return p.info;
    }

    // Xem đầu/ cuối nhưng không xóa
    public Bike peekFront() {
        if (isEmpty()) return null;
        return front.info;
    }

    public Bike peekRear() {
        if (isEmpty()) return null;
        return rear.info;
    }

    // ===== Tìm kiếm / Kiểm tra =====
    // Vị trí 0-based tính từ front. Không thấy -> -1
    public int indexOfByCode(String code) {
        if (code == null) return -1;
        QNode cur = front;
        int idx = 0;
        while (cur != null) {
            Bike b = cur.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) return idx;
                }
            }
            cur = cur.next;
            idx = idx + 1;
        }
        return -1;
    }

    public boolean containsByCode(String code) {
        return indexOfByCode(code) != -1;
    }

    // Xóa phần tử đầu tiên (gần front nhất) có code khớp. Trả true nếu xóa được.
    // Lưu ý: queue thuần ít dùng thao tác này, nhưng lab hay hỏi nên thêm cho đủ bộ.
    public boolean removeFirstMatchByCode(String code) {
        if (isEmpty()) return false;
        if (code == null) return false;

        // nếu trúng ngay front
        if (front.info != null && front.info.getCode() != null) {
            if (front.info.getCode().equals(code)) {
                dequeue();
                return true;
            }
        }

        QNode prev = front;
        QNode cur = front.next;
        while (cur != null) {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        prev.next = cur.next;
                        if (cur == rear) {
                            rear = prev;
                        }
                        cur.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    // ===== In/duyệt =====
    public void printFrontToRear() {
        if (isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        QNode cur = front;
        int idx = 0;
        while (cur != null) {
            System.out.println("[" + idx + "] " + cur.info);
            cur = cur.next;
            idx = idx + 1;
        }
    }
}

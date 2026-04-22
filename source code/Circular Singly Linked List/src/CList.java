import java.util.Comparator;
import java.util.function.Consumer;

public class CList {
    private CNode tail;  // node cuối; head = tail.next khi không rỗng
    private int size;

    public CList() {
        tail = null;
        size = 0;
    }

    // ===== CƠ BẢN =====
    public boolean isEmpty() { return tail == null; }
    public int size() { return size; }

    public void clear() {
        tail = null;
        size = 0;
    }

    // Lấy head an toàn
    private CNode head() {
        if (tail == null) return null;
        return tail.next;
    }

    // ===== THÊM PHẦN TỬ =====
    // O(1)
    public void addFirst(Bike x) {
        CNode p = new CNode(x);
        if (tail == null) {
            tail = p;
            p.next = p;           // 1 phần tử: tự trỏ về mình
        } else {
            p.next = tail.next;   // p trỏ đến head cũ
            tail.next = p;        // tail trỏ đến head mới
        }
        size = size + 1;
    }

    // O(1)
    public void addLast(Bike x) {
        CNode p = new CNode(x);
        if (tail == null) {
            tail = p;
            p.next = p;
        } else {
            p.next = tail.next;   // trỏ về head
            tail.next = p;        // gắn p sau tail
            tail = p;             // cập nhật tail
        }
        size = size + 1;
    }

    // O(n) — chèn tại vị trí index (0..size)
    public void addAt(int index, Bike x) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        if (index == 0) {
            addFirst(x);
            return;
        }
        if (index == size) {
            addLast(x);
            return;
        }
        CNode p = new CNode(x);
        CNode h = head();
        int i = 0;
        CNode prev = null;
        CNode curr = h;
        while (i < index) {
            prev = curr;
            curr = curr.next;
            i = i + 1;
        }
        prev.next = p;
        p.next = curr;
        size = size + 1;
    }

    // ===== TRUY CẬP =====
    public Bike getFirst() {
        if (tail == null) return null;
        return tail.next.info;
    }

    public Bike getLast() {
        if (tail == null) return null;
        return tail.info;
    }

    public Bike getAt(int index) {
        CNode n = nodeAtChecked(index);
        return n.info;
    }

    public void setAt(int index, Bike newVal) {
        CNode n = nodeAtChecked(index);
        n.info = newVal;
    }

    // ===== TÌM KIẾM THEO CODE =====
    public int indexOfByCode(String code) {
        if (tail == null) return -1;
        CNode h = head();
        CNode curr = h;
        int idx = 0;
        int steps = 0;
        while (steps < size) {
            if (curr.info != null) {
                String c = curr.info.getCode();
                if (c != null) {
                    if (c.equals(code)) return idx;
                }
            }
            curr = curr.next;
            idx = idx + 1;
            steps = steps + 1;
        }
        return -1;
    }

    public boolean containsByCode(String code) {
        return indexOfByCode(code) != -1;
    }

    // ===== XÓA PHẦN TỬ =====
    // O(1)
    public Bike removeFirst() {
        if (tail == null) return null;
        CNode h = tail.next;
        Bike val = h.info;

        if (size == 1) {
            tail = null;
            size = 0;
            return val;
        }

        tail.next = h.next;   // bỏ head
        h.next = null;        // ngắt sạch
        size = size - 1;
        return val;
    }

    // O(n) — phải tìm node trước tail
    public Bike removeLast() {
        if (tail == null) return null;
        if (size == 1) {
            Bike v = tail.info;
            tail = null;
            size = 0;
            return v;
        }
        CNode h = head();
        CNode prev = null;
        CNode curr = h;
        // dừng tại curr == tail
        while (curr != tail) {
            prev = curr;
            curr = curr.next;
        }
        // prev là node trước tail
        Bike v = tail.info;
        prev.next = tail.next; // nối prev với head
        tail.next = null;
        tail = prev;           // cập nhật tail
        size = size - 1;
        return v;
    }

    // O(n) — xóa tại index (0..size-1)
    public Bike removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();

        CNode h = head();
        CNode prev = null;
        CNode curr = h;
        int i = 0;
        while (i < index) {
            prev = curr;
            curr = curr.next;
            i = i + 1;
        }
        Bike v = curr.info;
        prev.next = curr.next;
        curr.next = null;
        size = size - 1;
        return v;
    }

    // O(n) — xóa node có code
    public boolean removeByCode(String code) {
        if (tail == null) return false;

        // kiểm tra head
        CNode h = head();
        if (h.info != null && h.info.getCode() != null) {
            if (h.info.getCode().equals(code)) {
                removeFirst();
                return true;
            }
        }
        // duyệt còn lại
        CNode prev = h;
        CNode curr = h.next;
        int steps = 1; // đã kiểm tra head
        while (steps < size) {
            if (curr.info != null) {
                String c = curr.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (curr == tail) {
                            removeLast();
                            return true;
                        }
                        prev.next = curr.next;
                        curr.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            prev = curr;
            curr = curr.next;
            steps = steps + 1;
        }
        return false;
    }

    // ===== CHÈN/XÓA SAU CODE =====
    public boolean insertAfterCode(String code, Bike x) {
        if (tail == null) return false;
        CNode h = head();
        CNode curr = h;
        int steps = 0;
        while (steps < size) {
            if (curr.info != null) {
                String c = curr.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        CNode p = new CNode(x);
                        p.next = curr.next;
                        curr.next = p;
                        if (curr == tail) { // chèn sau tail => tail mới là p
                            tail = p;
                        }
                        size = size + 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
            steps = steps + 1;
        }
        return false;
    }

    public boolean removeAfterCode(String code) {
        if (tail == null) return false;
        if (size == 1) return false;

        CNode h = head();
        CNode curr = h;
        int steps = 0;

        while (steps < size) {
            if (curr.info != null) {
                String c = curr.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        // node sau curr là target
                        CNode target = curr.next;
                        if (target == curr) return false; // chỉ có 1 phần tử
                        if (target == tail) {
                            // xóa tail => giống removeLast nhưng nhanh hơn vì đã có prev = curr
                            curr.next = target.next; // nối curr sang head
                            tail = curr;             // cập nhật tail
                            target.next = null;
                            size = size - 1;
                            return true;
                        }
                        // target là node thường
                        curr.next = target.next;
                        target.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
            steps = steps + 1;
        }
        return false;
    }

    // ===== ĐẢO NGƯỢC =====
    // Cách làm an toàn: tạm "mở" vòng thành danh sách đơn tuyến tính, reverse, rồi nối vòng lại.
    public void reverse() {
        if (size <= 1) return;

        CNode oldTail = tail;
        CNode oldHead = oldTail.next;

        // mở vòng
        oldTail.next = null;

        // reverse danh sách đơn thường
        CNode prev = null;
        CNode curr = oldHead;
        while (curr != null) {
            CNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        // sau vòng lặp: prev là head mới (chính là oldTail), oldHead là tail mới
        CNode newHead = prev;
        tail = oldHead;       // tail mới là head cũ
        tail.next = newHead;  // khép vòng lại
    }

    // ===== DUYỆT/IN =====
    public void printAll() {
        if (tail == null) {
            System.out.println("(empty)");
            return;
        }
        CNode h = head();
        CNode curr = h;
        int idx = 0;
        do {
            System.out.println("[" + idx + "] " + curr.info);
            curr = curr.next;
            idx = idx + 1;
        } while (curr != h);
    }

    public void forEach(Consumer<Bike> action) {
        if (tail == null) return;
        CNode h = head();
        CNode curr = h;
        do {
            action.accept(curr.info);
            curr = curr.next;
        } while (curr != h);
    }

    // ===== SẮP XẾP ỔN ĐỊNH (hoán đổi info, O(n^2)) =====
    public void stableSortBy(Comparator<Bike> cmp) {
        if (size <= 1) return;
        CNode h = head();
        CNode i = h;
        int stepsI = 0;
        while (stepsI < size) {
            CNode j = i.next;
            int stepsJ = stepsI + 1;
            while (stepsJ < size) {
                if (cmp.compare(i.info, j.info) > 0) {
                    Bike t = i.info;
                    i.info = j.info;
                    j.info = t;
                }
                j = j.next;
                stepsJ = stepsJ + 1;
            }
            i = i.next;
            stepsI = stepsI + 1;
        }
    }

    // ===== HÀM PHỤ =====
    private CNode nodeAtChecked(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        return nodeAt(index);
    }

    private CNode nodeAt(int index) {
        CNode h = head();
        CNode curr = h;
        int i = 0;
        while (i < index) {
            curr = curr.next;
            i = i + 1;
        }
        return curr;
    }
}

import java.util.Comparator;
import java.util.function.Consumer;

public class CDList {
    private CDNode tail;  // nếu không rỗng: head = tail.next; head.prev = tail
    private int size;

    public CDList() {
        tail = null;
        size = 0;
    }

    // ===== CƠ BẢN =====
    public boolean isEmpty() { return tail == null; }
    public int size() { return size; }
    public void clear() { tail = null; size = 0; }

    // Head tiện dụng
    private CDNode head() {
        if (tail == null) return null;
        return tail.next;
    }

    // ===== THÊM PHẦN TỬ =====
    // O(1)
    public void addFirst(Bike x) {
        CDNode p = new CDNode(x);
        if (tail == null) {
            tail = p;
            p.next = p;
            p.prev = p;
        } else {
            CDNode h = tail.next; // head cũ
            p.next = h;
            p.prev = tail;
            h.prev = p;
            tail.next = p;        // p trở thành head mới
        }
        size = size + 1;
    }

    // O(1)
    public void addLast(Bike x) {
        CDNode p = new CDNode(x);
        if (tail == null) {
            tail = p;
            p.next = p;
            p.prev = p;
        } else {
            CDNode h = tail.next;
            p.next = h;
            p.prev = tail;
            tail.next = p;
            h.prev = p;
            tail = p;             // cập nhật tail
        }
        size = size + 1;
    }

    // O(n) — chèn tại index (0..size)
    public void addAt(int index, Bike x) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        if (index == 0) { addFirst(x); return; }
        if (index == size) { addLast(x); return; }

        CDNode at = nodeAt(index); // node hiện tại tại vị trí index
        CDNode p = new CDNode(x);

        p.prev = at.prev;
        p.next = at;
        at.prev.next = p;
        at.prev = p;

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
        CDNode n = nodeAtChecked(index);
        return n.info;
    }

    public void setAt(int index, Bike newVal) {
        CDNode n = nodeAtChecked(index);
        n.info = newVal;
    }

    // ===== TÌM KIẾM THEO CODE =====
    public int indexOfByCode(String code) {
        if (tail == null) return -1;
        CDNode h = head();
        CDNode cur = h;
        int idx = 0;
        do {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) return idx;
                }
            }
            cur = cur.next;
            idx = idx + 1;
        } while (cur != h);
        return -1;
    }

    public boolean containsByCode(String code) {
        return indexOfByCode(code) != -1;
    }

    // ===== XÓA PHẦN TỬ =====
    // O(1)
    public Bike removeFirst() {
        if (tail == null) return null;
        CDNode h = tail.next;
        Bike val = h.info;

        if (size == 1) {
            tail = null;
            size = 0;
            return val;
        }
        // bỏ head
        CDNode newHead = h.next;
        tail.next = newHead;
        newHead.prev = tail;
        h.next = null;
        h.prev = null;
        size = size - 1;
        return val;
    }

    // O(1)
    public Bike removeLast() {
        if (tail == null) return null;
        Bike val = tail.info;
        if (size == 1) {
            tail = null;
            size = 0;
            return val;
        }
        // bỏ tail
        CDNode newTail = tail.prev;
        CDNode h = tail.next;  // head
        newTail.next = h;
        h.prev = newTail;
        tail.next = null;
        tail.prev = null;
        tail = newTail;
        size = size - 1;
        return val;
    }

    // O(n)
    public Bike removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();

        CDNode t = nodeAt(index);
        Bike v = t.info;

        t.prev.next = t.next;
        t.next.prev = t.prev;
        t.prev = null;
        t.next = null;

        size = size - 1;
        return v;
    }

    public boolean removeByCode(String code) {
        if (tail == null) return false;
        CDNode h = head();
        CDNode cur = h;
        do {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (cur == h) {
                            removeFirst();
                            return true;
                        }
                        if (cur == tail) {
                            removeLast();
                            return true;
                        }
                        cur.prev.next = cur.next;
                        cur.next.prev = cur.prev;
                        cur.prev = null;
                        cur.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            cur = cur.next;
        } while (cur != h);
        return false;
    }

    // ===== CHÈN/XÓA TRƯỚC-SAU CODE =====
    public boolean insertAfterCode(String code, Bike x) {
        if (tail == null) return false;
        CDNode h = head();
        CDNode cur = h;
        do {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (cur == tail) { // chèn sau tail -> addLast
                            addLast(x);
                            return true;
                        }
                        CDNode p = new CDNode(x);
                        p.next = cur.next;
                        p.prev = cur;
                        cur.next.prev = p;
                        cur.next = p;
                        size = size + 1;
                        return true;
                    }
                }
            }
            cur = cur.next;
        } while (cur != h);
        return false;
    }

    public boolean insertBeforeCode(String code, Bike x) {
        if (tail == null) return false;
        CDNode h = head();
        CDNode cur = h;
        do {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (cur == h) { // chèn trước head -> addFirst
                            addFirst(x);
                            return true;
                        }
                        CDNode p = new CDNode(x);
                        p.prev = cur.prev;
                        p.next = cur;
                        cur.prev.next = p;
                        cur.prev = p;
                        size = size + 1;
                        return true;
                    }
                }
            }
            cur = cur.next;
        } while (cur != h);
        return false;
    }

    public boolean removeAfterCode(String code) {
        if (tail == null) return false;
        if (size == 1) return false;

        CDNode h = head();
        CDNode cur = h;
        do {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        CDNode target = cur.next;
                        if (target == cur) return false; // 1 phần tử
                        if (target == tail) {
                            removeLast();
                            return true;
                        }
                        cur.next = target.next;
                        target.next.prev = cur;
                        target.prev = null;
                        target.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            cur = cur.next;
        } while (cur != h);
        return false;
    }

    public boolean removeBeforeCode(String code) {
        if (tail == null) return false;
        if (size == 1) return false;

        CDNode h = head();
        CDNode cur = h;
        do {
            if (cur.info != null) {
                String c = cur.info.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        CDNode target = cur.prev;
                        if (target == cur) return false; // 1 phần tử
                        if (target == h) {
                            removeFirst();
                            return true;
                        }
                        target.prev.next = cur;
                        cur.prev = target.prev;
                        target.prev = null;
                        target.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            cur = cur.next;
        } while (cur != h);
        return false;
    }

    // ===== ĐẢO NGƯỢC =====
    // Đảo vòng bằng cách hoán đổi prev/next cho từng node (không phá vòng)
    public void reverse() {
        if (size <= 1) return;

        CDNode h = head();
        CDNode cur = h;
        int steps = 0;
        while (steps < size) {
            CDNode tmp = cur.next;
            cur.next = cur.prev;
            cur.prev = tmp;
            cur = tmp;
            steps = steps + 1;
        }
        // Sau khi đảo hết liên kết, head và tail hoán vai
        tail = h; // head cũ trở thành tail mới
    }

    // ===== DUYỆT/IN =====
    public void printForward() {
        if (tail == null) {
            System.out.println("(empty)");
            return;
        }
        CDNode h = head();
        CDNode cur = h;
        int idx = 0;
        do {
            System.out.println("[" + idx + "] " + cur.info);
            cur = cur.next;
            idx = idx + 1;
        } while (cur != h);
    }

    public void printBackward() {
        if (tail == null) {
            System.out.println("(empty)");
            return;
        }
        CDNode h = head();
        CDNode cur = tail; // bắt đầu từ tail
        int idx = size - 1;
        do {
            System.out.println("[" + idx + "] " + cur.info);
            cur = cur.prev;
            idx = idx - 1;
        } while (cur != tail);
    }

    public void forEachForward(Consumer<Bike> action) {
        if (tail == null) return;
        CDNode h = head();
        CDNode cur = h;
        do {
            action.accept(cur.info);
            cur = cur.next;
        } while (cur != h);
    }

    public void forEachBackward(Consumer<Bike> action) {
        if (tail == null) return;
        CDNode cur = tail;
        do {
            action.accept(cur.info);
            cur = cur.prev;
        } while (cur != tail);
    }

    // ===== SẮP XẾP ỔN ĐỊNH (hoán đổi info, O(n^2)) =====
    public void stableSortBy(Comparator<Bike> cmp) {
        if (size <= 1) return;
        CDNode h = head();
        CDNode i = h;
        int stepsI = 0;
        while (stepsI < size) {
            CDNode j = i.next;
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
    private CDNode nodeAtChecked(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        return nodeAt(index);
    }

    private CDNode nodeAt(int index) {
        CDNode h = head();
        CDNode cur = h;
        int i = 0;
        while (i < index) {
            cur = cur.next;
            i = i + 1;
        }
        return cur;
    }
}

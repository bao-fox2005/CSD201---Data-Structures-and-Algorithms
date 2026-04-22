import java.util.Comparator;
import java.util.function.Consumer;

public class DList {
    private DNode head;
    private DNode tail;
    private int size;

    public DList() {
        head = null;
        tail = null;
        size = 0;
    }

    // ===== CƠ BẢN =====
    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // ===== THÊM PHẦN TỬ =====
    public void addFirst(Bike x) {
        DNode p = new DNode(x);
        if (isEmpty()) {
            head = p;
            tail = p;
        } else {
            p.next = head;
            head.prev = p;
            head = p;
        }
        size = size + 1;
    }

    public void addLast(Bike x) {
        DNode p = new DNode(x);
        if (isEmpty()) {
            head = p;
            tail = p;
        } else {
            tail.next = p;
            p.prev = tail;
            tail = p;
        }
        size = size + 1;
    }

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
        DNode curr = nodeAt(index); // node hiện tại ở vị trí index
        DNode p = new DNode(x);

        // chèn p trước curr
        p.prev = curr.prev;
        p.next = curr;
        curr.prev.next = p;
        curr.prev = p;

        size = size + 1;
    }

    // ===== TRUY CẬP =====
    public Bike getFirst() {
        if (isEmpty()) return null;
        return head.info;
    }

    public Bike getLast() {
        if (isEmpty()) return null;
        return tail.info;
    }

    public Bike getAt(int index) {
        DNode n = nodeAtChecked(index);
        return n.info;
    }

    public void setAt(int index, Bike newVal) {
        DNode n = nodeAtChecked(index);
        n.info = newVal;
    }

    // ===== TÌM KIẾM THEO CODE =====
    public int indexOfByCode(String code) {
        DNode curr = head;
        int idx = 0;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) return idx;
                }
            }
            curr = curr.next;
            idx = idx + 1;
        }
        return -1;
    }

    public boolean containsByCode(String code) {
        return indexOfByCode(code) != -1;
    }

    // ===== XÓA PHẦN TỬ =====
    public Bike removeFirst() {
        if (isEmpty()) return null;
        DNode p = head;
        if (size == 1) {
            head = null;
            tail = null;
            size = 0;
            return p.info;
        }
        head = head.next;
        head.prev = null;
        p.next = null;
        size = size - 1;
        return p.info;
    }

    public Bike removeLast() {
        if (isEmpty()) return null;
        if (size == 1) {
            return removeFirst();
        }
        DNode p = tail;
        tail = tail.prev;
        tail.next = null;
        p.prev = null;
        size = size - 1;
        return p.info;
    }

    public Bike removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();

        DNode target = nodeAt(index);
        // cắt target ra
        target.prev.next = target.next;
        target.next.prev = target.prev;
        target.prev = null;
        target.next = null;

        size = size - 1;
        return target.info;
    }

    public boolean removeByCode(String code) {
        DNode curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (curr == head) {
                            removeFirst();
                            return true;
                        }
                        if (curr == tail) {
                            removeLast();
                            return true;
                        }
                        curr.prev.next = curr.next;
                        curr.next.prev = curr.prev;
                        curr.prev = null;
                        curr.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
        }
        return false;
    }

    // ===== CHÈN SAU / CHÈN TRƯỚC CODE =====
    public boolean insertAfterCode(String code, Bike x) {
        DNode curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (curr == tail) {
                            addLast(x);
                            return true;
                        }
                        DNode p = new DNode(x);
                        p.next = curr.next;
                        p.prev = curr;
                        curr.next.prev = p;
                        curr.next = p;
                        size = size + 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
        }
        return false;
    }

    public boolean insertBeforeCode(String code, Bike x) {
        DNode curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (curr == head) {
                            addFirst(x);
                            return true;
                        }
                        DNode p = new DNode(x);
                        p.prev = curr.prev;
                        p.next = curr;
                        curr.prev.next = p;
                        curr.prev = p;
                        size = size + 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
        }
        return false;
    }

    public boolean removeAfterCode(String code) {
        DNode curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (curr.next == null) return false;
                        if (curr.next == tail) {
                            removeLast();
                            return true;
                        }
                        DNode target = curr.next;
                        curr.next = target.next;
                        target.next.prev = curr;
                        target.prev = null;
                        target.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
        }
        return false;
    }

    public boolean removeBeforeCode(String code) {
        DNode curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null) {
                    if (c.equals(code)) {
                        if (curr.prev == null) return false;
                        if (curr.prev == head) {
                            removeFirst();
                            return true;
                        }
                        DNode target = curr.prev;
                        target.prev.next = curr;
                        curr.prev = target.prev;
                        target.prev = null;
                        target.next = null;
                        size = size - 1;
                        return true;
                    }
                }
            }
            curr = curr.next;
        }
        return false;
    }

    // ===== ĐẢO NGƯỢC =====
    public void reverse() {
        if (size <= 1) return;

        DNode curr = head;
        DNode tmp = null;
        DNode oldHead = head;

        // đảo prev/next từng node
        while (curr != null) {
            tmp = curr.prev;
            curr.prev = curr.next;
            curr.next = tmp;
            curr = curr.prev; // vì đã hoán đổi, đi lùi prev (thực ra là next cũ)
        }

        // sau vòng lặp, tmp đang ở prev của null => là node mới head
        if (tmp != null) {
            head = tmp.prev;
        }
        tail = oldHead;
    }

    // ===== DUYỆT/IN =====
    public void printAllForward() {
        DNode curr = head;
        int idx = 0;
        while (curr != null) {
            System.out.println("[" + idx + "] " + curr.info);
            curr = curr.next;
            idx = idx + 1;
        }
    }

    public void printAllBackward() {
        DNode curr = tail;
        int idx = size - 1;
        while (curr != null) {
            System.out.println("[" + idx + "] " + curr.info);
            curr = curr.prev;
            idx = idx - 1;
        }
    }

    public void forEachForward(Consumer<Bike> action) {
        DNode curr = head;
        while (curr != null) {
            action.accept(curr.info);
            curr = curr.next;
        }
    }

    public void forEachBackward(Consumer<Bike> action) {
        DNode curr = tail;
        while (curr != null) {
            action.accept(curr.info);
            curr = curr.prev;
        }
    }

    // ===== SẮP XẾP ỔN ĐỊNH (hoán đổi info) =====
    public void stableSortBy(Comparator<Bike> cmp) {
        if (size <= 1) return;

        DNode i = head;
        while (i != null) {
            DNode j = i.next;
            while (j != null) {
                if (cmp.compare(i.info, j.info) > 0) {
                    Bike t = i.info;
                    i.info = j.info;
                    j.info = t;
                }
                j = j.next;
            }
            i = i.next;
        }
    }

    // ===== HÀM PHỤ TRỢ =====
    private DNode nodeAtChecked(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        return nodeAt(index);
    }

    private DNode nodeAt(int index) {
        // tối ưu: nếu index ở nửa đầu thì đi từ head, nửa sau thì đi từ tail
        if (index <= size / 2) {
            int i = 0;
            DNode curr = head;
            while (i < index) {
                curr = curr.next;
                i = i + 1;
            }
            return curr;
        } else {
            int i = size - 1;
            DNode curr = tail;
            while (i > index) {
                curr = curr.prev;
                i = i - 1;
            }
            return curr;
        }
    }
}

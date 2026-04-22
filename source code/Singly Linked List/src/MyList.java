import java.util.Comparator;
import java.util.function.Consumer;

public class MyList {
    private Node head;   // node đầu
    private Node tail;   // node cuối
    private int size;    // số phần tử

    public MyList() {
        head = null;
        tail = null;
        size = 0;
    }

    // ----- TIỆN ÍCH CƠ BẢN -----
    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    // ----- THÊM PHẦN TỬ -----
    public void addFirst(Bike x) {
        Node p = new Node(x);      // tạo node mới
        if (isEmpty()) {           // nếu DS rỗng
            head = p;              // head và tail cùng trỏ p
            tail = p;
        } else {                   // DS không rỗng
            p.next = head;         // nối p vào trước head
            head = p;              // cập nhật head
        }
        size = size + 1;           // cập nhật size
    }

    public void addLast(Bike x) {
        Node p = new Node(x);
        if (isEmpty()) {
            head = p;
            tail = p;
        } else {
            tail.next = p;         // nối p sau tail
            tail = p;              // cập nhật tail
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
        // duyệt tới node trước vị trí chèn
        Node prev = head;
        int i = 0;
        while (i < index - 1) {
            prev = prev.next;
            i = i + 1;
        }
        Node p = new Node(x);
        p.next = prev.next;
        prev.next = p;
        size = size + 1;
    }

    // ----- TRUY CẬP -----
    public Bike getFirst() {
        if (isEmpty()) return null;
        return head.info;
    }

    public Bike getLast() {
        if (isEmpty()) return null;
        return tail.info;
    }

    public Bike getAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        Node curr = head;
        int i = 0;
        while (i < index) {
            curr = curr.next;
            i = i + 1;
        }
        return curr.info;
    }

    public void setAt(int index, Bike newVal) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        Node curr = head;
        int i = 0;
        while (i < index) {
            curr = curr.next;
            i = i + 1;
        }
        curr.info = newVal;
    }

    // ----- TÌM KIẾM THEO CODE -----
    public int indexOfByCode(String code) {
        Node curr = head;
        int idx = 0;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null && c.equals(code)) {
                    return idx;
                }
            }
            curr = curr.next;
            idx = idx + 1;
        }
        return -1; // không thấy
    }

    public boolean containsByCode(String code) {
        return indexOfByCode(code) != -1;
    }

    // ----- XÓA PHẦN TỬ -----
    public Bike removeFirst() {
        if (isEmpty()) return null;         // không có gì để xóa
        Node p = head;                      // lưu node đầu
        head = head.next;                   // dời head sang node kế
        p.next = null;                      // ngắt liên kết cho sạch
        size = size - 1;                    // giảm size
        if (size == 0) {                    // nếu DS thành rỗng
            tail = null;                    // tail cũng null
        }
        return p.info;                      // trả về dữ liệu đã xóa
    }

    public Bike removeLast() {
        if (isEmpty()) return null;
        if (size == 1) {
            return removeFirst();           // xử lý chung
        }
        // duyệt tới node ngay trước tail
        Node prev = head;
        while (prev.next != tail) {
            prev = prev.next;
        }
        Node p = tail;          // node cuối để trả về
        prev.next = null;       // cắt đuôi
        tail = prev;            // cập nhật tail
        size = size - 1;
        return p.info;
    }

    public Bike removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
        }
        if (index == 0) {
            return removeFirst();
        }
        if (index == size - 1) {
            return removeLast();
        }
        // duyệt tới node trước vị trí cần xóa
        Node prev = head;
        int i = 0;
        while (i < index - 1) {
            prev = prev.next;
            i = i + 1;
        }
        Node target = prev.next;        // node cần xóa
        prev.next = target.next;        // móc nối bỏ qua target
        target.next = null;             // ngắt liên kết
        size = size - 1;
        return target.info;
    }

    public boolean removeByCode(String code) {
        if (isEmpty()) return false;

        // xóa ở đầu nếu trúng
        if (head.info != null && head.info.getCode() != null
                && head.info.getCode().equals(code)) {
            removeFirst();
            return true;
        }

        // duyệt để tìm node trước node cần xóa
        Node prev = head;
        Node curr = head.next;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null && c.equals(code)) {
                    // nếu xóa node cuối, cập nhật tail
                    if (curr == tail) {
                        tail = prev;
                    }
                    prev.next = curr.next;  // bỏ qua curr
                    curr.next = null;
                    size = size - 1;
                    return true;
                }
            }
            prev = curr;
            curr = curr.next;
        }
        return false; // không thấy
    }

    // ----- CHÈN/XÓA SAU CODE -----
    public boolean insertAfterCode(String code, Bike x) {
        if (isEmpty()) return false;
        Node curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null && c.equals(code)) {
                    Node p = new Node(x);
                    p.next = curr.next;   // nối p vào sau curr
                    curr.next = p;
                    if (curr == tail) {   // nếu chèn sau tail, cập nhật tail
                        tail = p;
                    }
                    size = size + 1;
                    return true;
                }
            }
            curr = curr.next;
        }
        return false;
    }

    public boolean removeAfterCode(String code) {
        if (isEmpty()) return false;
        Node curr = head;
        while (curr != null) {
            Bike b = curr.info;
            if (b != null) {
                String c = b.getCode();
                if (c != null && c.equals(code)) {
                    // nếu không có node sau thì không xóa được
                    if (curr.next == null) {
                        return false;
                    }
                    Node target = curr.next;
                    curr.next = target.next;  // bỏ qua node sau
                    if (target == tail) {     // nếu xóa node cuối, cập nhật tail
                        tail = curr;
                    }
                    target.next = null;
                    size = size - 1;
                    return true;
                }
            }
            curr = curr.next;
        }
        return false;
    }

    // ----- ĐẢO NGƯỢC DANH SÁCH -----
    public void reverse() {
        if (size <= 1) return;  // 0 hoặc 1 phần tử thì không cần làm gì

        Node prev = null;       // con trỏ trước
        Node curr = head;       // con trỏ hiện tại
        Node oldHead = head;    // lưu old head để về sau cập nhật tail

        // duyệt toàn bộ và đảo liên kết next
        while (curr != null) {
            Node next = curr.next;  // lưu node kế
            curr.next = prev;       // đảo mũi tên về trước
            prev = curr;            // dời prev lên curr
            curr = next;            // nhảy sang node kế
        }

        head = prev;      // prev lúc này là node mới đầu
        tail = oldHead;   // tail là head cũ
    }

    // ----- DUYỆT/IN -----
    public void printAll() {
        Node curr = head;
        int idx = 0;
        while (curr != null) {
            System.out.println("[" + idx + "] " + curr.info);
            curr = curr.next;
            idx = idx + 1;
        }
    }

    public void forEach(Consumer<Bike> action) {
        Node curr = head;
        while (curr != null) {
            action.accept(curr.info);
            curr = curr.next;
        }
    }

    // ----- SẮP XẾP ỔN ĐỊNH (hoán đổi info giữa các node) -----
    // Dùng selection/bubble kiểu đơn giản cho LinkedList (O(n^2)).
    public void stableSortBy(Comparator<Bike> cmp) {
        if (size <= 1) return;

        Node i = head;
        while (i != null) {
            Node j = i.next;
            while (j != null) {
                // nếu i > j theo tiêu chí cmp thì hoán đổi info
                if (cmp.compare(i.info, j.info) > 0) {
                    Bike tmp = i.info;
                    i.info = j.info;
                    j.info = tmp;
                }
                j = j.next;
            }
            i = i.next;
        }
    }
}

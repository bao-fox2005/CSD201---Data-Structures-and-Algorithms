public class Node {
    Bike info;   // dữ liệu lưu trong node
    Node next;   // liên kết đến node kế tiếp

    // Tạo node mới với info, next mặc định là null
    public Node(Bike x) {
        this.info = x;
        this.next = null;
    }

    // Tạo node mới với info và next cho trước (nếu cần)
    public Node(Bike x, Node next) {
        this.info = x;
        this.next = next;
    }
}

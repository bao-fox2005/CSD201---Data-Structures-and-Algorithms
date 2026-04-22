public class DNode {
    Bike info;
    DNode prev;
    DNode next;

    public DNode(Bike x) {
        this.info = x;
        this.prev = null;
        this.next = null;
    }

    public DNode(Bike x, DNode prev, DNode next) {
        this.info = x;
        this.prev = prev;
        this.next = next;
    }
}

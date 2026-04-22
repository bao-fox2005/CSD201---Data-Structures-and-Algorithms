public class CDNode {
    Bike info;
    CDNode prev;
    CDNode next;

    public CDNode(Bike x) {
        this.info = x;
        this.prev = null;
        this.next = null;
    }
}

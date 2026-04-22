public class Main {
    public static void main(String[] args) {
        // Queue không giới hạn
        MyQueue q = new MyQueue();

        // Enqueue
        q.enqueue(new Bike("B01", "Bao", 500.0, 15));
        q.enqueue(new Bike("B02", "Chi", 700.0, 12));
        q.enqueue(new Bike("B03", "An",  900.0, 13));
        q.enqueue(new Bike("B04", "Huy", 650.0, 14));

        System.out.println("== Queue (front -> rear) ==");
        q.printFrontToRear();
        System.out.println("size = " + q.size());

        // Peek
        System.out.println("\npeekFront = " + q.peekFront());
        System.out.println("peekRear  = " + q.peekRear());

        // Tìm kiếm
        System.out.println("\nindexOf(B03) = " + q.indexOfByCode("B03"));
        System.out.println("contains(B99) = " + q.containsByCode("B99"));

        // removeFirstMatchByCode
        System.out.println("\nremoveFirstMatchByCode(B03) = " + q.removeFirstMatchByCode("B03"));
        q.printFrontToRear();
        System.out.println("size = " + q.size());

        // Dequeue
        System.out.println("\ndequeue = " + q.dequeue());
        q.printFrontToRear();
        System.out.println("size = " + q.size());

        System.out.println("\ndequeue = " + q.dequeue());
        q.printFrontToRear();
        System.out.println("size = " + q.size());

        // Queue có capacity
        System.out.println("\n=== Queue capacity = 3 ===");
        MyQueue limited = new MyQueue(3);
        System.out.println("enqueue B10 -> " + limited.enqueue(new Bike("B10", "X", 100.0, 10)));
        System.out.println("enqueue B11 -> " + limited.enqueue(new Bike("B11", "Y", 110.0, 11)));
        System.out.println("enqueue B12 -> " + limited.enqueue(new Bike("B12", "Z", 120.0, 12)));
        System.out.println("enqueue B13 -> " + limited.enqueue(new Bike("B13", "T", 130.0, 13))); // false
        limited.printFrontToRear();
        System.out.println("isFull = " + limited.isFull());

        // Clear
        System.out.println("\nClear queue limited");
        limited.clear();
        limited.printFrontToRear();
        System.out.println("size = " + limited.size());
    }
}

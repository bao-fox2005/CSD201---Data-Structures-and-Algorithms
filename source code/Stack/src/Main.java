public class Main {
    public static void main(String[] args) {
        MyStack st = new MyStack();

        // Push vài Bike
        st.push(new Bike("B01", "Bao", 500.0, 15));
        st.push(new Bike("B02", "Chi", 700.0, 12));
        st.push(new Bike("B03", "An",  900.0, 13));

        System.out.println("== Stack (top -> bottom) ==");
        st.printTopDown();
        System.out.println("size = " + st.size());

        System.out.println("\npeek = " + st.peek());

        System.out.println("\npop = " + st.pop());
        st.printTopDown();
        System.out.println("size = " + st.size());

        st.push(new Bike("B04", "Huy", 650.0, 14));
        System.out.println("\nSau khi push B04:");
        st.printTopDown();

        System.out.println("\nLấy ra hết:");
        while (!st.isEmpty()) {
            System.out.println("pop -> " + st.pop());
        }
        st.printTopDown();
    }
}

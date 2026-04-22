import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        CDList list = new CDList();

        list.addLast(new Bike("B03", "An",  900.0, 13));
        list.addFirst(new Bike("B01", "Bao", 500.0, 15));
        list.addAt(1, new Bike("B02", "Chi", 700.0, 12));
        list.addLast(new Bike("B05", "Dung", 1200.0, 11));
        list.addLast(new Bike("B04", "Huy",  650.0, 14));

        System.out.println("== Forward ==");
        list.printForward();
        System.out.println("== Backward ==");
        list.printBackward();

        System.out.println("\nFirst: " + list.getFirst());
        System.out.println("Last : " + list.getLast());
        System.out.println("At(2): " + list.getAt(2));

        System.out.println("\ninsertAfter B02 -> B06:");
        list.insertAfterCode("B02", new Bike("B06", "Lan", 880.0, 10));
        list.printForward();

        System.out.println("\ninsertBefore B03 -> B00:");
        list.insertBeforeCode("B03", new Bike("B00", "Minh", 400.0, 16));
        list.printForward();

        System.out.println("\nremoveAfter B02:");
        list.removeAfterCode("B02");
        list.printForward();

        System.out.println("\nremoveBefore B03:");
        list.removeBeforeCode("B03");
        list.printForward();

        System.out.println("\nremoveByCode(B04): " + list.removeByCode("B04"));
        list.printForward();

        System.out.println("\nremoveAt(2): " + list.removeAt(2));
        list.printForward();

        System.out.println("\nremoveFirst: " + list.removeFirst());
        list.printForward();

        System.out.println("\nremoveLast: " + list.removeLast());
        list.printForward();

        System.out.println("\nReverse:");
        list.reverse();
        list.printForward();

        System.out.println("\nSort by weight ↑:");
        Comparator<Bike> byWeightAsc = new Comparator<Bike>() {
            @Override
            public int compare(Bike a, Bike b) {
                if (a.getWeight() < b.getWeight()) return -1;
                if (a.getWeight() > b.getWeight()) return 1;
                return a.getCode().compareTo(b.getCode());
            }
        };
        list.stableSortBy(byWeightAsc);
        list.printForward();

        System.out.println("\nDone. size = " + list.size());
    }
}

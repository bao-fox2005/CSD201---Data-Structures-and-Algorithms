import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        CList list = new CList();

        // Thêm dữ liệu
        list.addLast(new Bike("B03", "An",  900.0, 13));
        list.addFirst(new Bike("B01", "Bao", 500.0, 15));
        list.addAt(1, new Bike("B02", "Chi", 700.0, 12));
        list.addLast(new Bike("B05", "Dung", 1200.0, 11));
        list.addLast(new Bike("B04", "Huy",  650.0, 14));

        System.out.println("== Ban đầu ==");
        list.printAll();

        System.out.println("\nFirst: " + list.getFirst());
        System.out.println("Last : " + list.getLast());
        System.out.println("At(2): " + list.getAt(2));

        System.out.println("\ninsertAfter B02 -> B06:");
        list.insertAfterCode("B02", new Bike("B06", "Lan", 880.0, 10));
        list.printAll();

        System.out.println("\nremoveAfter B02:");
        list.removeAfterCode("B02");
        list.printAll();

        System.out.println("\nremoveByCode(B04): " + list.removeByCode("B04"));
        list.printAll();

        System.out.println("\nremoveAt(2): " + list.removeAt(2));
        list.printAll();

        System.out.println("\nremoveFirst: " + list.removeFirst());
        list.printAll();

        System.out.println("\nremoveLast: " + list.removeLast());
        list.printAll();

        System.out.println("\nReverse:");
        list.reverse();
        list.printAll();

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
        list.printAll();

        System.out.println("\nDone. size = " + list.size());
    }
}

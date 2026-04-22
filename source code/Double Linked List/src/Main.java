import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        DList list = new DList();

        // Thêm dữ liệu mẫu
        list.addLast(new Bike("B03", "An",  900.0, 13));
        list.addFirst(new Bike("B01", "Bao", 500.0, 15));
        list.addAt(1, new Bike("B02", "Chi", 700.0, 12));
        list.addLast(new Bike("B05", "Dung", 1200.0, 11));
        list.addLast(new Bike("B04", "Huy",  650.0, 14));

        System.out.println("== Forward ==");
        list.printAllForward();
        System.out.println("== Backward ==");
        list.printAllBackward();

        // Truy cập
        System.out.println("\nFirst: " + list.getFirst());
        System.out.println("Last : " + list.getLast());
        System.out.println("At(2): " + list.getAt(2));

        // Chèn trước/sau code
        System.out.println("\ninsertAfter B02 -> B06");
        list.insertAfterCode("B02", new Bike("B06", "Lan", 880.0, 10));
        list.printAllForward();

        System.out.println("\ninsertBefore B03 -> B00");
        list.insertBeforeCode("B03", new Bike("B00", "Minh", 400.0, 16));
        list.printAllForward();

        // Xóa theo vị trí và code
        System.out.println("\nremoveAt(3): " + list.removeAt(3));
        list.printAllForward();

        System.out.println("\nremoveByCode(B04): " + list.removeByCode("B04"));
        list.printAllForward();

        // Xóa sau/trước code
        System.out.println("\nremoveAfterCode(B02): " + list.removeAfterCode("B02"));
        list.printAllForward();

        System.out.println("\nremoveBeforeCode(B03): " + list.removeBeforeCode("B03"));
        list.printAllForward();

        // Đảo ngược
        System.out.println("\nReverse:");
        list.reverse();
        list.printAllForward();

        // Sắp xếp theo weight ↑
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
        list.printAllForward();

        // Sắp xếp theo price ↓
        System.out.println("\nSort by price ↓:");
        Comparator<Bike> byPriceDesc = new Comparator<Bike>() {
            @Override
            public int compare(Bike a, Bike b) {
                if (a.getPrice() > b.getPrice()) return -1;
                if (a.getPrice() < b.getPrice()) return 1;
                return a.getCode().compareTo(b.getCode());
            }
        };
        list.stableSortBy(byPriceDesc);
        list.printAllForward();

        System.out.println("\nDone. size = " + list.size());
    }
}

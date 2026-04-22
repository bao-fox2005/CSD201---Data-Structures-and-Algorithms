import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        MyList list = new MyList();

        // Thêm dữ liệu mẫu
        list.addLast(new Bike("B03", "An",  900.0, 13));
        list.addFirst(new Bike("B01", "Bao", 500.0, 15));
        list.addAt(1, new Bike("B02", "Chi", 700.0, 12));
        list.addLast(new Bike("B05", "Dung", 1200.0, 11));
        list.addLast(new Bike("B04", "Huy",  650.0, 14));

        System.out.println("== Danh sách ban đầu ==");
        list.printAll();

        // Lấy và set
        System.out.println("\nFirst: " + list.getFirst());
        System.out.println("Last : " + list.getLast());
        System.out.println("At(2): " + list.getAt(2));

        // Tìm theo code
        System.out.println("\nindexOf B04 = " + list.indexOfByCode("B04"));
        System.out.println("contains B99 = " + list.containsByCode("B99"));

        // Chèn sau code
        System.out.println("\nChèn sau B02:");
        list.insertAfterCode("B02", new Bike("B06", "Lan", 880.0, 10));
        list.printAll();

        // Xóa theo vị trí
        System.out.println("\nremoveAt(3): " + list.removeAt(3));
        list.printAll();

        // Xóa theo code
        System.out.println("\nremoveByCode(B04): " + list.removeByCode("B04"));
        list.printAll();

        // Đảo ngược
        System.out.println("\nĐảo ngược:");
        list.reverse();
        list.printAll();

        // Sắp xếp theo weight tăng dần
        System.out.println("\nSắp xếp theo weight ↑:");
        Comparator<Bike> byWeightAsc = new Comparator<Bike>() {
            @Override
            public int compare(Bike a, Bike b) {
                if (a.getWeight() < b.getWeight()) return -1;
                if (a.getWeight() > b.getWeight()) return 1;
                return a.getCode().compareTo(b.getCode()); // phụ: ổn định theo code
            }
        };
        list.stableSortBy(byWeightAsc);
        list.printAll();

        // Sắp xếp theo price giảm dần
        System.out.println("\nSắp xếp theo price ↓:");
        Comparator<Bike> byPriceDesc = new Comparator<Bike>() {
            @Override
            public int compare(Bike a, Bike b) {
                if (a.getPrice() > b.getPrice()) return -1;
                if (a.getPrice() < b.getPrice()) return 1;
                return a.getCode().compareTo(b.getCode());
            }
        };
        list.stableSortBy(byPriceDesc);
        list.printAll();
    }
}

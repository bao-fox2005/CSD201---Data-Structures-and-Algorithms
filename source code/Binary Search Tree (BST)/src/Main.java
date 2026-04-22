public class Main {
    public static void main(String[] args) {
        BSTree t = new BSTree();

        // Insert
        t.insert(new Bike("B03", "An",  900.0, 13));
        t.insert(new Bike("B01", "Bao", 500.0, 15));
        t.insert(new Bike("B05", "Dung",1200.0,11));
        t.insert(new Bike("B02", "Chi", 700.0, 12));
        t.insert(new Bike("B04", "Huy", 650.0, 14));
        // trùng code (bị từ chối)
        System.out.println("Insert trùng B04 -> " + t.insert(new Bike("B04", "ZZ", 1.0, 1)));

        // Traversal
        System.out.println("\nIn-order   (sorted by code):");
        t.inOrder();
        System.out.println("Pre-order  :");
        t.preOrder();
        System.out.println("Post-order :");
        t.postOrder();
        System.out.println("Level-order:");
        t.levelOrder();

        // Size / Height / Count
        System.out.println("\nsize = " + t.size());
        System.out.println("height = " + t.height());
        System.out.println("leaves = " + t.countLeaves());
        System.out.println("internal = " + t.countInternalNodes());

        // Min / Max / Search
        System.out.println("\nmin = " + t.min());
        System.out.println("max = " + t.max());
        System.out.println("search B02 = " + t.search("B02"));
        System.out.println("contains B99 = " + t.contains("B99"));

        // Successor / Predecessor
        System.out.println("\nsuccessor(B03) = " + t.successor("B03"));
        System.out.println("predecessor(B03) = " + t.predecessor("B03"));

        // Kth smallest
        System.out.println("\nkthSmallest(1) = " + t.kthSmallest(1));
        System.out.println("kthSmallest(3) = " + t.kthSmallest(3));
        System.out.println("kthSmallest(5) = " + t.kthSmallest(5));

        // Range search
        System.out.println("\nrangeSearch [B02..B04]:");
        t.rangeSearch("B02", "B04");

        // Delete các case
        System.out.println("\nDelete B02 (node có thể 0/1/2 con tùy cấu hình): " + t.delete("B02"));
        t.inOrder();

        System.out.println("Delete min: " + t.deleteMin());
        t.inOrder();

        System.out.println("Delete max: " + t.deleteMax());
        t.inOrder();

        System.out.println("Delete B03: " + t.delete("B03"));
        t.inOrder();

        // Clear
        System.out.println("\nClear tree");
        t.clear();
        System.out.println("size = " + t.size());
        t.inOrder();
    }
}

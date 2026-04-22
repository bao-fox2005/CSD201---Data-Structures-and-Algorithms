import java.util.LinkedList;
import java.util.Queue;

public class BSTree {
    private BSTNode root;
    private int size;

    public BSTree() {
        root = null;
        size = 0;
    }

    // ===== Trạng thái / tiện ích cơ bản =====
    public boolean isEmpty() { return root == null; }
    public int size() { return size; }
    public void clear() { root = null; size = 0; }

    // So sánh key theo code
    private int cmp(String a, String b) {
        if (a == null && b == null) return 0;
        if (a == null) return -1;
        if (b == null) return 1;
        return a.compareTo(b);
    }

    // ===== Insert (không cho trùng code) =====
    public boolean insert(Bike x) {
        if (x == null) return false;
        String key = x.getCode();
        if (key == null) return false;

        if (root == null) {
            root = new BSTNode(x);
            size = size + 1;
            return true;
        }
        BSTNode p = root;
        BSTNode parent = null;
        while (p != null) {
            parent = p;
            int c = cmp(key, p.info.getCode());
            if (c == 0) {
                return false; // trùng code
            }
            if (c < 0) {
                p = p.left;
            } else {
                p = p.right;
            }
        }
        BSTNode newNode = new BSTNode(x);
        if (cmp(key, parent.info.getCode()) < 0) {
            parent.left = newNode;
        } else {
            parent.right = newNode;
        }
        size = size + 1;
        return true;
    }

    // ===== Search / Contains =====
    public Bike search(String code) {
        BSTNode p = root;
        while (p != null) {
            int c = cmp(code, p.info.getCode());
            if (c == 0) return p.info;
            if (c < 0) p = p.left; else p = p.right;
        }
        return null;
    }

    public boolean contains(String code) {
        return search(code) != null;
    }

    // ===== Min / Max =====
    private BSTNode minNode(BSTNode r) {
        if (r == null) return null;
        BSTNode p = r;
        while (p.left != null) p = p.left;
        return p;
    }

    private BSTNode maxNode(BSTNode r) {
        if (r == null) return null;
        BSTNode p = r;
        while (p.right != null) p = p.right;
        return p;
    }

    public Bike min() {
        BSTNode m = minNode(root);
        if (m == null) return null;
        return m.info;
    }

    public Bike max() {
        BSTNode m = maxNode(root);
        if (m == null) return null;
        return m.info;
    }

    // ===== Traversal =====
    public void inOrder() {
        inOrder(root);
        System.out.println();
    }

    private void inOrder(BSTNode r) {
        if (r == null) return;
        inOrder(r.left);
        System.out.print(r.info + " ");
        inOrder(r.right);
    }

    public void preOrder() {
        preOrder(root);
        System.out.println();
    }

    private void preOrder(BSTNode r) {
        if (r == null) return;
        System.out.print(r.info + " ");
        preOrder(r.left);
        preOrder(r.right);
    }

    public void postOrder() {
        postOrder(root);
        System.out.println();
    }

    private void postOrder(BSTNode r) {
        if (r == null) return;
        postOrder(r.left);
        postOrder(r.right);
        System.out.print(r.info + " ");
    }

    public void levelOrder() {
        if (root == null) {
            System.out.println();
            return;
        }
        Queue<BSTNode> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            BSTNode u = q.poll();
            System.out.print(u.info + " ");
            if (u.left != null) q.add(u.left);
            if (u.right != null) q.add(u.right);
        }
        System.out.println();
    }

    // ===== Height / Đếm =====
    public int height() {
        return height(root);
    }

    private int height(BSTNode r) {
        if (r == null) return -1; // chiều cao cây rỗng = -1; 1 node = 0
        int hl = height(r.left);
        int hr = height(r.right);
        if (hl > hr) return hl + 1; else return hr + 1;
    }

    public int countNodes() { return size; }

    public int countLeaves() {
        return countLeaves(root);
    }

    private int countLeaves(BSTNode r) {
        if (r == null) return 0;
        if (r.left == null && r.right == null) return 1;
        int a = countLeaves(r.left);
        int b = countLeaves(r.right);
        return a + b;
    }

    public int countInternalNodes() {
        return countInternalNodes(root);
    }

    private int countInternalNodes(BSTNode r) {
        if (r == null) return 0;
        if (r.left == null && r.right == null) return 0;
        int a = countInternalNodes(r.left);
        int b = countInternalNodes(r.right);
        return 1 + a + b;
    }

    // ===== Delete theo code (3 case) =====
    public boolean delete(String code) {
        int before = size;
        root = delete(root, code);
        return size < before;
    }

    private BSTNode delete(BSTNode r, String code) {
        if (r == null) return null;
        int c = cmp(code, r.info.getCode());
        if (c < 0) {
            r.left = delete(r.left, code);
            return r;
        }
        if (c > 0) {
            r.right = delete(r.right, code);
            return r;
        }
        // gặp node cần xóa: r
        if (r.left == null && r.right == null) {
            size = size - 1;
            return null;
        }
        if (r.left == null) {
            size = size - 1;
            return r.right;
        }
        if (r.right == null) {
            size = size - 1;
            return r.left;
        }
        // 2 con: lấy successor (min của cây con phải)
        BSTNode succ = minNode(r.right);
        r.info = succ.info; // chép dữ liệu
        r.right = delete(r.right, succ.info.getCode()); // xóa succ thật sự
        return r;
    }

    // ===== Xóa min / max =====
    public Bike deleteMin() {
        if (root == null) return null;
        BSTNode m = minNode(root);
        if (m == null) return null;
        Bike val = m.info;
        root = delete(root, m.info.getCode());
        return val;
    }

    public Bike deleteMax() {
        if (root == null) return null;
        BSTNode m = maxNode(root);
        if (m == null) return null;
        Bike val = m.info;
        root = delete(root, m.info.getCode());
        return val;
    }

    // ===== Successor / Predecessor theo code =====
    public Bike successor(String code) {
        BSTNode cur = root;
        BSTNode succ = null;
        while (cur != null) {
            int c = cmp(code, cur.info.getCode());
            if (c < 0) {
                succ = cur;
                cur = cur.left;
            } else if (c > 0) {
                cur = cur.right;
            } else {
                if (cur.right != null) {
                    succ = minNode(cur.right);
                }
                break;
            }
        }
        if (succ == null) return null;
        return succ.info;
    }

    public Bike predecessor(String code) {
        BSTNode cur = root;
        BSTNode pred = null;
        while (cur != null) {
            int c = cmp(code, cur.info.getCode());
            if (c > 0) {
                pred = cur;
                cur = cur.right;
            } else if (c < 0) {
                cur = cur.left;
            } else {
                if (cur.left != null) {
                    pred = maxNode(cur.left);
                }
                break;
            }
        }
        if (pred == null) return null;
        return pred.info;
    }

    // ===== K-th smallest (1-based) =====
    public Bike kthSmallest(int k) {
        if (k <= 0) return null;
        Counter ct = new Counter();
        return kthSmallest(root, k, ct);
    }

    private static class Counter { int v = 0; }

    private Bike kthSmallest(BSTNode r, int k, Counter ct) {
        if (r == null) return null;
        Bike leftRes = kthSmallest(r.left, k, ct);
        if (leftRes != null) return leftRes;

        ct.v = ct.v + 1;
        if (ct.v == k) return r.info;

        Bike rightRes = kthSmallest(r.right, k, ct);
        if (rightRes != null) return rightRes;

        return null;
    }

    // ===== Range search [low..high] theo code (in ra) =====
    public void rangeSearch(String low, String high) {
        rangeSearch(root, low, high);
        System.out.println();
    }

    private void rangeSearch(BSTNode r, String low, String high) {
        if (r == null) return;
        int cl = cmp(r.info.getCode(), low);
        int ch = cmp(r.info.getCode(), high);

        if (cl >= 0) {
            rangeSearch(r.left, low, high);
        }
        if (cl >= 0 && ch <= 0) {
            System.out.print(r.info + " ");
        }
        if (ch <= 0) {
            rangeSearch(r.right, low, high);
        }
    }
}

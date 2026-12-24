import anaslib.tree.BinarySearchTree;

public class MainTree {
    public static void main(String[] args) {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};
        for (int k : keys) {
            bst.insert(k);
        }

        System.out.println("Inorder (terurut): " + bst.inorder());
        System.out.println("Preorder         : " + bst.preorder());
        System.out.println("Postorder        : " + bst.postorder());
        System.out.println("Level-order      : " + bst.levelOrder());
        System.out.println("Size / Height    : " + bst.size() + " / " + bst.height());
        System.out.println("Jumlah daun      : " + bst.leafCount());
        System.out.println("Min / Max        : " + bst.min() + " / " + bst.max());
        System.out.println("Cari 60 / 99     : " + bst.contains(60) + " / " + bst.contains(99));
        System.out.println("Duplikat 50      : " + bst.insert(50));

        bst.remove(20);
        bst.remove(50);
        System.out.println("Hapus 20 & 50    : " + bst.inorder() + " (size=" + bst.size() + ")");

        bst.clear();
        System.out.println("Setelah clear    : empty=" + bst.isEmpty() + ", level=" + bst.levelOrder());

        BinarySearchTree<String> kamus = new BinarySearchTree<>();
        kamus.insert("Mangga");
        kamus.insert("Apel");
        kamus.insert("Jeruk");
        kamus.insert("Durian");
        System.out.println("BST String       : " + kamus + " (min=" + kamus.min() + ", max=" + kamus.max() + ")");
    }
}

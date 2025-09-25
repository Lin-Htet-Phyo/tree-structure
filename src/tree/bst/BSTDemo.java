package tree.bst;

public class BSTDemo {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();

        // Insert values
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            bst.root = bst.insert(bst.root, val);
        }

        /*
                50
               /  \
             30    70
            / \    / \
          20  40  60  80
        */

        // Print inorder (sorted order)
        System.out.print("Inorder (sorted): ");
        bst.inorder(bst.root);
        System.out.println();

        // Search
        System.out.println("Search 40: " + bst.search(bst.root, 40)); // true
        System.out.println("Search 90: " + bst.search(bst.root, 90)); // false

        // Delete
        System.out.println("Delete 20 (leaf node)...");
        bst.root = bst.delete(bst.root, 20);
        bst.inorder(bst.root);
        System.out.println();

        System.out.println("Delete 30 (one child)...");
        bst.root = bst.delete(bst.root, 30);
        bst.inorder(bst.root);
        System.out.println();

        System.out.println("Delete 50 (two children)...");
        bst.root = bst.delete(bst.root, 50);
        bst.inorder(bst.root);
    }
}

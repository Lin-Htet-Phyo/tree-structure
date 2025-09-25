package tree.search.tree;

public class TreeDemo {
    public static void main(String[] args) {
        BST bst = new BST();

        // ✅ Insert nodes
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

        // ✅ Traversals
        System.out.print("Preorder: ");
        bst.preorder(bst.root); // 50 30 20 40 70 60 80
        System.out.println();

        System.out.print("Inorder: ");
        bst.inorder(bst.root); // 20 30 40 50 60 70 80
        System.out.println();

        System.out.print("Postorder: ");
        bst.postorder(bst.root); // 20 40 30 60 80 70 50
        System.out.println();

        System.out.print("Level-order: ");
        bst.levelOrder(bst.root); // 50 30 70 20 40 60 80
        System.out.println();

        // ✅ Searching
        System.out.println("Search 40: " + bst.search(bst.root, 40)); // true
        System.out.println("Search 90: " + bst.search(bst.root, 90)); // false

        // ✅ Deletion
        System.out.println("Delete 20 (leaf node)...");
        bst.root = bst.delete(bst.root, 20);
        bst.inorder(bst.root); // 30 40 50 60 70 80
        System.out.println();

        System.out.println("Delete 30 (one child)...");
        bst.root = bst.delete(bst.root, 30);
        bst.inorder(bst.root); // 40 50 60 70 80
        System.out.println();

        System.out.println("Delete 50 (two children)...");
        bst.root = bst.delete(bst.root, 50);
        bst.inorder(bst.root); // 40 60 70 80
    }
}

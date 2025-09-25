package tree.traversal;

public class TreeDemo {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        // Manually creating the tree
        tree.root = new Node(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);
        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        System.out.print("Preorder: ");
        tree.preorder(tree.root); // Output: 1 2 4 5 3
        System.out.println();

        System.out.print("Inorder: ");
        tree.inorder(tree.root); // Output: 4 2 5 1 3
        System.out.println();

        System.out.print("Postorder: ");
        tree.postorder(tree.root); // Output: 4 5 2 3 1
        System.out.println();

        System.out.print("Level Order: ");
        tree.levelOrder(tree.root); // Output: 1 2 3 4 5
    }
}

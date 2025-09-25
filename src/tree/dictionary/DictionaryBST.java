package tree.dictionary;

public class DictionaryBST {
    String word;
    DictionaryBST left, right;

    DictionaryBST(String word) {
        this.word = word;
    }

    // ✅ Insert word
    DictionaryBST insert(DictionaryBST root, String word) {
        if (root == null) {
            return new DictionaryBST(word);
        }

        if (word.compareTo(root.word) < 0) {
            root.left = insert(root.left, word);
        } else if (word.compareTo(root.word) > 0) {
            root.right = insert(root.right, word);
        }
        return root;
    }

    // ✅ Search word
    boolean search(DictionaryBST root, String word) {
        if (root == null) {
            return false;
        }
        if (root.word.equals(word)) {
            return true;
        }
        return word.compareTo(root.word) < 0 ? search(root.left, word) : search(root.right, word);
    }

    // ✅ Delete word
    DictionaryBST delete(DictionaryBST root, String word) {
        if(root == null) {
            return null;
        }

        if (word.compareTo(root.word) < 0) {
            root.left = delete(root.left, word);
        } else if (word.compareTo(root.word) > 0) {
            root.right = delete(root.right, word);
        } else {
            // Case 1: No child
            if (root.left == null && root.right == null) {
                return null;
            }
                // Case 2: One child
            else if (root.left == null) {
                return root.right;
            }
            else if (root.right == null) {
                return root.left;
            }
            // Case 3: Two children
            DictionaryBST minNode = findMin(root.right);
            root.word = minNode.word;
            root.right = delete(root.right, minNode.word);
        }

        return root;
    }

    DictionaryBST findMin(DictionaryBST root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    // ✅ Display dictionary (inorder = sorted order)
    void inorder(DictionaryBST root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.word + " ");
            inorder(root.right);
        }
    }

    // ✅ Autocomplete suggestions (prefix search)
    void autocomplete(DictionaryBST root, String prefix) {
        if (root == null) {
            return;
        }

        if (root.word.startsWith(prefix)) {
            System.out.print(root.word + " ");
        }

        if (prefix.compareTo(root.word) < 0) {
            autocomplete(root.left, prefix);
        } else {
            autocomplete(root.right, prefix);
        }
    }

}

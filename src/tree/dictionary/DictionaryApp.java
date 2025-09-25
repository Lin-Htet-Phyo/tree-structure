package tree.dictionary;

import java.util.Scanner;

public class DictionaryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DictionaryBST dict = new DictionaryBST("mango"); // Initial root
        DictionaryBST root = dict;

        while (true) {
            System.out.println("\n===== Dictionary / Autocomplete App =====");
            System.out.println("1. Insert word");
            System.out.println("2. Search word");
            System.out.println("3. Delete word");
            System.out.println("4. Show all words (sorted)");
            System.out.println("5. Autocomplete (suggest words)");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter word to insert: ");
                    String word = sc.nextLine();
                    root = dict.insert(root, word);
                    System.out.println("✅ Inserted: " + word);
                    break;

                case 2:
                    System.out.print("Enter word to search: ");
                    String searchWord = sc.nextLine();
                    System.out.println(dict.search(root, searchWord)
                            ? "✅ Found in dictionary!"
                            : "❌ Not found.");
                    break;

                case 3:
                    System.out.print("Enter word to delete: ");
                    String deleteWord = sc.nextLine();
                    root = dict.delete(root, deleteWord);
                    System.out.println("✅ Deleted: " + deleteWord);
                    break;

                case 4:
                    System.out.print("📖 Dictionary words: ");
                    dict.inorder(root);
                    System.out.println();
                    break;

                case 5:
                    System.out.print("Enter prefix: ");
                    String prefix = sc.nextLine();
                    System.out.print("🔍 Suggestions: ");
                    dict.autocomplete(root, prefix);
                    System.out.println();
                    break;

                case 6:
                    System.out.println("👋 Exiting Dictionary App. Goodbye!");
                    return;

                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
    }
}

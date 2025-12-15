import recursionexample.BST;

public class TestBST {
    public static void main(String[] args) {

        // Create a BST
        BST<String> tree = new BST<>();

        tree.insert("Green");
        tree.insert("Mabel");
        tree.insert("Teal");
        tree.insert("Blue");
        tree.insert("Jade");
        tree.insert("Purple");
        tree.insert("Danube");

        // Traverse tree
        System.out.print("Inorder (sorted): ");
        tree.inorder();

        System.out.print("\nPostorder: ");
        tree.postorder();

        System.out.print("\nPreorder: ");
        tree.preorder();

        // Example usage of your new methods
        System.out.println("\n\nHeight: " + tree.height());
        System.out.println("Leaf count: " + tree.countLeaves());
        System.out.println("Min: " + tree.min());
        System.out.println("Max: " + tree.max());
        System.out.println("Sorted list: " + tree.toSortedList());
        System.out.println("Balanced? " + tree.isBalanced());
    }
}

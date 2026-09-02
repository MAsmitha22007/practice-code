public class Tree {
    class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.right = null;
            this.left = null;
        }
    }

    public static void main(String[] args) {
        Tree tree = new Tree();

        Node root = tree.new Node(10);
        root.left = tree.new Node(5);
        root.right = tree.new Node(20);
        root.left.left = tree.new Node(2);
        root.left.right = tree.new Node(7);

        System.out.println("Tree created successfully!");
        System.out.println();
        System.out.println("      " + root.data);
        System.out.println("     / \\"  );
        System.out.println("    " + root.left.data +"   " + root.right.data);
        System.out.println("   / \\");
        System.out.println("  " + root.left.data + "   " + root.left.right.data);
    }
}
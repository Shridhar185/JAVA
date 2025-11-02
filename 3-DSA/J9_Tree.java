// BSTOperations.java

class Node {
    int data;
    Node left, right;

    // Constructor
    Node(int val) {
        data = val;
        left = right = null;
    }
}

public class J9_Tree {

    // Insert node in BST, returns updated root
    static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (val < root.data) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    // Inorder traversal (left, root, right)
    static void inorder(Node root) {
        if (root == null) return;

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Main method to test BST operations
    public static void main(String[] args) {
        Node root = null;

        root = insert(root, 5);
        root = insert(root, 3);
        root = insert(root, 7);
        root = insert(root, 2);
        root = insert(root, 4);

        System.out.print("Inorder Traversal: ");
        inorder(root); // Expected output: 2 3 4 5 7
    }
}

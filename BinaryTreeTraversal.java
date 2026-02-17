import java.util.Scanner;
class Node {
    int data;
    Node left, right;
    Node(int value) {
        data = value;
        left = right = null;
    }
}
public class BinaryTreeTraversal {
    static Node createNode(int value) {
        return new Node(value);
    }
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }
    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter root value: ");
        Node root = createNode(sc.nextInt());
        System.out.print("Enter left child of root: ");
        root.left = createNode(sc.nextInt());
        System.out.print("Enter right child of root: ");
        root.right = createNode(sc.nextInt());
        System.out.print("Enter left child of left node: ");
        root.left.left = createNode(sc.nextInt());
        System.out.print("Enter right child of left node: ");
        root.left.right = createNode(sc.nextInt());
        System.out.print("Enter left child of right node: ");
        root.right.left = createNode(sc.nextInt());
        System.out.print("Enter right child of right node: ");
        root.right.right = createNode(sc.nextInt());
        System.out.print("\nInorder Traversal: ");
        inorder(root);
        System.out.print("\nPreorder Traversal: ");
        preorder(root);
        System.out.print("\nPostorder Traversal: ");
        postorder(root);
        sc.close();
    }
}

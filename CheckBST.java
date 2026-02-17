import java.util.Scanner;
public class CheckBST {
    static class Node {
        int data;
        Node left, right;
        Node(int value) {
            data = value;
            left = right = null;
        }
    }
    static Node insert(Node root, int value) {
        if (root == null)
            return new Node(value);
        if (value < root.data)
            root.left = insert(root.left, value);
        else
            root.right = insert(root.right, value);
        return root;
    }
    static boolean isBST(Node node, int min, int max) {
        if (node == null)
            return true;
        if (node.data <= min || node.data >= max)
            return false;
        return isBST(node.left, min, node.data) &&
               isBST(node.right, node.data, max);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = null;
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        System.out.println("Enter node values:");
        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            root = insert(root, value);
        }
        if (isBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE))
            System.out.println("The given binary tree is a BST");
        else
            System.out.println("The given binary tree is not a BST");
        sc.close();
    }
}

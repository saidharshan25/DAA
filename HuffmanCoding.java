import java.util.PriorityQueue;
import java.util.Scanner;
class HuffmanNode {
    char ch;
    int freq;
    HuffmanNode left, right;
    HuffmanNode(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
        left = right = null;
    }
}
public class HuffmanCoding {
    static void printCodes(HuffmanNode root, String code) {
        if (root == null)
            return;
        if (root.left == null && root.right == null) {
            System.out.println(root.ch + " : " + code);
            return;
        }
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();
        char[] chars = new char[n];
        int[] freq = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter character and frequency: ");
            chars[i] = sc.next().charAt(0);
            freq[i] = sc.nextInt();
        }
        PriorityQueue<HuffmanNode> pq =
                new PriorityQueue<>((a, b) -> a.freq - b.freq);
        for (int i = 0; i < n; i++) {
            pq.add(new HuffmanNode(chars[i], freq[i]));
        }
        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();
            HuffmanNode parent =new HuffmanNode('-', left.freq + right.freq);
            parent.left = left;
            parent.right = right;
            pq.add(parent);
        }
        HuffmanNode root = pq.poll();
        System.out.println("\nHuffman Codes:");
        printCodes(root, "");
        sc.close();
    }
}

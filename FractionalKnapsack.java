import java.util.Scanner;
class Item {
    int weight;
    int profit;
    double ratio;
    Item(int weight, int profit) {
        this.weight = weight;
        this.profit = profit;
        this.ratio = (double) profit / weight;
    }
}
public class FractionalKnapsack {
    static void knapsack(Item[] items, int n, int capacity) {
        double totalProfit = 0.0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (items[i].ratio < items[j].ratio) {
                    Item temp = items[i];
                    items[i] = items[j];
                    items[j] = temp;
                }
            }
        }
        System.out.println("Item\tWeight\tProfit\tFraction Taken");
        for (int i = 0; i < n; i++) {
            if (capacity == 0)
                break;
            if (items[i].weight <= capacity) {
                capacity -= items[i].weight;
                totalProfit += items[i].profit;
                System.out.println((i + 1) + "\t" + items[i].weight + "\t" +
                                   items[i].profit + "\t1.0");
            } else {
                double fraction = (double) capacity / items[i].weight;
                totalProfit += items[i].profit * fraction;
                System.out.println((i + 1) + "\t" + items[i].weight + "\t" +
                                   items[i].profit + "\t" + fraction);
                capacity = 0;
            }
        }
        System.out.println("Maximum Profit = " + totalProfit);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter weight and profit of item " + (i + 1) + ": ");
            int weight = sc.nextInt();
            int profit = sc.nextInt();
            items[i] = new Item(weight, profit);
        }
        System.out.print("Enter knapsack capacity: ");
        int capacity = sc.nextInt();
        knapsack(items, n, capacity);
        sc.close();
    }
}

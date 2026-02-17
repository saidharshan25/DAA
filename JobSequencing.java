import java.util.Scanner;
class Job {
    int id;
    int deadline;
    int profit;
    Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}
public class JobSequencing {
    static void jobSequence(Job[] jobs, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (jobs[i].profit < jobs[j].profit) {
                    Job temp = jobs[i];
                    jobs[i] = jobs[j];
                    jobs[j] = temp;
                }
            }
        }
        int maxDeadline = 0;
        for (int i = 0; i < n; i++) {
            if (jobs[i].deadline > maxDeadline)
                maxDeadline = jobs[i].deadline;
        }
        int[] slot = new int[maxDeadline];
        boolean[] filled = new boolean[maxDeadline];
        for (int i = 0; i < n; i++) {
            for (int j = jobs[i].deadline - 1; j >= 0; j--) {
                if (!filled[j]) {
                    slot[j] = jobs[i].id;
                    filled[j] = true;
                    break;
                }
            }
        }
        System.out.print("Job sequence: ");
        for (int i = 0; i < maxDeadline; i++) {
            if (filled[i])
                System.out.print("J" + slot[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();
        Job[] jobs = new Job[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter job id, deadline and profit: ");
            int id = sc.nextInt();
            int deadline = sc.nextInt();
            int profit = sc.nextInt();
            jobs[i] = new Job(id, deadline, profit);
        }
        jobSequence(jobs, n);
        sc.close();
    }
}

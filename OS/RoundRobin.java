import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] pid = new int[n];
        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] remaining = new int[n];
        int[] completion = new int[n];
        int[] turnaround = new int[n];
        int[] waiting = new int[n];

        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("Enter arrival time and burst time for P" + pid[i] + ": ");
            arrival[i] = sc.nextInt();
            burst[i] = sc.nextInt();
            remaining[i] = burst[i];
        }

        System.out.print("Enter time quantum: ");
        int quantum = sc.nextInt();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arrival[j] > arrival[j + 1]) {
                    int temp = arrival[j];
                    arrival[j] = arrival[j + 1];
                    arrival[j + 1] = temp;

                    temp = burst[j];
                    burst[j] = burst[j + 1];
                    burst[j + 1] = temp;

                    temp = remaining[j];
                    remaining[j] = remaining[j + 1];
                    remaining[j + 1] = temp;

                    temp = pid[j];
                    pid[j] = pid[j + 1];
                    pid[j + 1] = temp;
                }
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        boolean[] inQueue = new boolean[n];
        int currentTime = 0;
        int completed = 0;

        if (n > 0) {
            currentTime = arrival[0];
            queue.add(0);
            inQueue[0] = true;
        }

        while (completed < n) {
            if (queue.isEmpty()) {
                for (int i = 0; i < n; i++) {
                    if (remaining[i] > 0) {
                        currentTime = arrival[i];
                        queue.add(i);
                        inQueue[i] = true;
                        break;
                    }
                }
            }

            int idx = queue.poll();
            int execTime = Math.min(quantum, remaining[idx]);
            remaining[idx] -= execTime;
            currentTime += execTime;

            for (int i = 0; i < n; i++) {
                if (!inQueue[i] && remaining[i] > 0 && arrival[i] <= currentTime) {
                    queue.add(i);
                    inQueue[i] = true;
                }
            }

            if (remaining[idx] > 0) {
                queue.add(idx);
            } else {
                completion[idx] = currentTime;
                turnaround[idx] = completion[idx] - arrival[idx];
                waiting[idx] = turnaround[idx] - burst[idx];
                completed++;
            }
        }

        double totalWT = 0, totalTAT = 0;
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            totalWT += waiting[i];
            totalTAT += turnaround[i];
            System.out.println("P" + pid[i] + "\t" + arrival[i] + "\t" + burst[i] + "\t" +
                    completion[i] + "\t" + turnaround[i] + "\t" + waiting[i]);
        }

        System.out.printf("\nAverage Turnaround Time: %.2f\n", totalTAT / n);
        System.out.printf("Average Waiting Time: %.2f\n", totalWT / n);
        sc.close();
    }
}

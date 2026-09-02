import java.util.*;

class Job {
    char id;       // Job ID
    int deadline;  // Deadline
    int profit;    // Profit

    Job(char id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}

public  class JobSequencing {
    // Function to schedule jobs for maximum profit
    static void scheduleJobs(Job[] jobs, int n) {
        // Step 1: Sort jobs by decreasing profit
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);

        // Step 2: Find maximum deadline
        int maxDeadline = 0;
        for (Job job : jobs) {
            if (job.deadline > maxDeadline) {
                maxDeadline = job.deadline;
            }
        }

        // Step 3: Create time slots
        char[] result = new char[maxDeadline];
        boolean[] slot = new boolean[maxDeadline];

        // Step 4: Allocate jobs
        for (Job job : jobs) {
            // Find a free slot before deadline
            for (int j = Math.min(maxDeadline, job.deadline) - 1; j >= 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = job.id;
                    break;
                }
            }
        }

        // Print scheduled jobs
        System.out.print("Job sequence for max profit: ");
        for (int i = 0; i < maxDeadline; i++) {
            if (slot[i]) {
                System.out.print(result[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        Job[] jobs = {
                new Job('A', 2, 100),
                new Job('B', 1, 19),
                new Job('C', 2, 27),
                new Job('D', 1, 25),
                new Job('E', 3, 15)
        };

        scheduleJobs(jobs, jobs.length);
    }
}
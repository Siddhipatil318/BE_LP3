// JobSequencingSimple.java
import java.util.*;

class Job {
    int id, deadline, profit;
    Job(int i, int d, int p) { id = i; deadline = d; profit = p; }
}

public class jobsequencing {
    public static void main(String[] args) {
        Job[] jobs = {
            new Job(1, 2, 100),
            new Job(2, 1, 19),
            new Job(3, 2, 27),
            new Job(4, 1, 25),
            new Job(5, 3, 15)
        };
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
        int max = 3; // maximum deadline
        int[] slot = new int[max + 1];
        boolean[] filled = new boolean[max + 1];
        int profit = 0;

        for (Job j : jobs) {
            for (int d = j.deadline; d > 0; d--) {
                if (!filled[d]) {
                    filled[d] = true;
                    slot[d] = j.id;
                    profit += j.profit;
                    break;
                }
            }
        }

        System.out.println("Job order:");
        for (int i = 1; i <= max; i++)
            if (filled[i]) System.out.print("J" + slot[i] + " ");
        System.out.println("\nTotal Profit: " + profit);
    }
}




// // File: JobSequencing.java
// import java.util.*;

// class Job {
//     String id;
//     int deadline;
//     int profit;
//     Job(String id, int deadline, int profit) {
//         this.id = id; this.deadline = deadline; this.profit = profit;
//     }
// }

// public class JobSequencing {
//     public static List<Job> scheduleJobs(Job[] jobs) {
//         // Sort jobs by descending profit
//         Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
//         int maxDeadline = 0;
//         for (Job j : jobs) maxDeadline = Math.max(maxDeadline, j.deadline);
//         String[] slot = new String[maxDeadline + 1]; // 1..maxDeadline
//         Arrays.fill(slot, null);
//         List<Job> scheduled = new ArrayList<>();
//         for (Job job : jobs) {
//             // find a free slot for this job (latest possible)
//             for (int d = Math.min(maxDeadline, job.deadline); d >= 1; d--) {
//                 if (slot[d] == null) {
//                     slot[d] = job.id;
//                     scheduled.add(job);
//                     break;
//                 }
//             }
//         }
//         return scheduled;
//     }

//     public static void main(String[] args) {
//         // Example usage
//         Job[] jobs = {
//             new Job("J1", 2, 100),
//             new Job("J2", 1, 19),
//             new Job("J3", 2, 27),
//             new Job("J4", 1, 25),
//             new Job("J5", 3, 15)
//         };

//         List<Job> res = scheduleJobs(jobs);
//         System.out.println("Scheduled jobs to maximize profit (in order of scheduling):");
//         int totalProfit = 0;
//         for (Job j : res) {
//             System.out.println(j.id + " (deadline=" + j.deadline + ", profit=" + j.profit + ")");
//             totalProfit += j.profit;
//         }
//         System.out.println("Total Profit = " + totalProfit);
//     }
// }

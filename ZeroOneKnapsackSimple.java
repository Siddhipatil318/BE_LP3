// ZeroOneKnapsackSimple.java
public class ZeroOneKnapsackSimple {
    public static void main(String[] args) {
        int[] val = {60, 100, 120};
        int[] wt = {10, 20, 30};
        int W = 50, n = val.length;
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= W; w++) {
                if (wt[i - 1] <= w)
                    dp[i][w] = Math.max(val[i - 1] + dp[i - 1][w - wt[i - 1]], dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }
        System.out.println("Maximum value: " + dp[n][W]);
    }
}




// // File: ZeroOneKnapsack.java
// import java.util.*;

// public class ZeroOneKnapsack {
//     // returns max value and prints chosen items
//     public static int knapSack(int W, int[] wt, int[] val, int n) {
//         int[][] dp = new int[n + 1][W + 1];
//         for (int i = 0; i <= n; i++) {
//             for (int w = 0; w <= W; w++) {
//                 if (i == 0 || w == 0) dp[i][w] = 0;
//                 else if (wt[i - 1] <= w) dp[i][w] = Math.max(val[i - 1] + dp[i - 1][w - wt[i - 1]], dp[i - 1][w]);
//                 else dp[i][w] = dp[i - 1][w];
//             }
//         }
//         // Find which items are included
//         int res = dp[n][W];
//         System.out.println("Maximum value = " + res);
//         int w = W;
//         System.out.println("Selected items (indexing from 0):");
//         for (int i = n; i > 0 && res > 0; i--) {
//             if (res == dp[i - 1][w]) continue; // item i-1 not included
//             else {
//                 System.out.println("Item " + (i - 1) + " (weight=" + wt[i - 1] + ", value=" + val[i - 1] + ")");
//                 res -= val[i - 1];
//                 w -= wt[i - 1];
//             }
//         }
//         return dp[n][W];
//     }

//     public static void main(String[] args) {
//         int[] val = {60, 100, 120};
//         int[] wt = {10, 20, 30};
//         int W = 50;
//         knapSack(W, wt, val, val.length);
//     }
// }

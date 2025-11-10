
// import java.util.Scanner;
import java.util.Scanner;

public class fibonacci{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int first = 0, second = 1;
        int stepCount = 0; // To count steps

        System.out.println("Fibonacci Series:");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");
            stepCount++; 

            int next = first + second;
            stepCount++; 
            first = second;
            second = next;
            stepCount += 2;
        }

        System.out.println("\nTotal steps executed: " + stepCount);
        sc.close();
    }
}


// // // File: FibonacciWithStepCount.java
// import java.util.Scanner;

// public class fibonacci {
//     static long recursiveCalls = 0;

//     // Recursive Fibonacci (very slow for large n) - counts calls
//     public static long fibRecursive(int n) {
//         recursiveCalls++;
//         if (n <= 1) return n;
//         return fibRecursive(n - 1) + fibRecursive(n - 2);
//     }

//     // Iterative Fibonacci - counts loop steps (number of additions)
//     public static long[] fibIterative(int n) {
//         long[] result = new long[Math.max(1, n)];
//         if (n >= 1) result[0] = 0;
//         if (n >= 2) result[1] = 1;
//         long steps = 0;
//         for (int i = 2; i < n; i++) {
//             result[i] = result[i - 1] + result[i - 2];
//             steps++; // one addition per iteration
//         }
//         // We'll print the step count separately to keep return value pure
//         System.out.println("Iterative step count (number of additions) = " + steps);
//         return result;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter n (number of Fibonacci numbers to generate, e.g., 10): ");
//         int n = sc.nextInt();
//         if (n <= 0) {
//             System.out.println("n must be positive.");
//             return;
//         }

//         System.out.println("\n--- Iterative Fibonacci ---");
//         long[] it = fibIterative(n);
//         for (int i = 0; i < it.length; i++) System.out.print(it[i] + (i + 1 < it.length ? ", " : "\n"));

//         System.out.println("\n--- Recursive Fibonacci (with call count) ---");
//         recursiveCalls = 0;
//         for (int i = 0; i < n; i++) {
//             long val = fibRecursive(i);
//             System.out.println("F(" + i + ") = " + val + "    recursive calls so far: " + recursiveCalls);
//         }

//         sc.close();
//     }
// }

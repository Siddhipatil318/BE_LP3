// BinomialCoeffSimple.java
public class BinomialCoeffSimple {
    public static void main(String[] args) {
        int n = 5;
        int[][] C = new int[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i)
                    C[i][j] = 1;
                else
                    C[i][j] = C[i - 1][j - 1] + C[i - 1][j];
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}




// // File: BinomialCoefficientsDP.java
// public class BinomialCoefficientsDP {
//     // Build Pascal triangle up to n and print row n
//     public static long[][] buildPascal(int n) {
//         long[][] C = new long[n + 1][n + 1];
//         for (int i = 0; i <= n; i++) {
//             for (int j = 0; j <= i; j++) {
//                 if (j == 0 || j == i) C[i][j] = 1;
//                 else C[i][j] = C[i - 1][j - 1] + C[i - 1][j];
//             }
//         }
//         return C;
//     }

//     public static void main(String[] args) {
//         int n = 10; // compute up to row 10
//         long[][] C = buildPascal(n);
//         System.out.println("Pascal triangle up to row " + n + ":");
//         for (int i = 0; i <= n; i++) {
//             for (int j = 0; j <= i; j++) System.out.print(C[i][j] + " ");
//             System.out.println();
//         }
//         // Example: print nCr for n=10
//         System.out.println("\nRow " + n + " coefficients:");
//         for (int r = 0; r <= n; r++) System.out.println("C(" + n + "," + r + ") = " + C[n][r]);
//     }
// }

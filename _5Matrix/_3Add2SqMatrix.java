// Given two square matrices a[][] and b[][]. Compute the sum of these two matrices and store the result in the matrix a[][] itself.
// Input: a[][] = [[1, 2], [3, 4]], b[][] = [[4, 3], [2, 1]]
// Output: [[5, 5], [5, 5]]

public class _3Add2SqMatrix {
    public static void main(String[] args) {
        int a[][] = {
                { 1, 2 },
                { 3, 4 }
        };
        int b[][] = {
                { 4, 3 },
                { 2, 1 }
        };
        addMat(a, b);

        // Print the result matrix
        // System.out.print("[");
        // for (int i = 0; i < a.length; i++) {
        //     System.out.print("[");
        //     for (int j = 0; j < a[i].length; j++) {
        //         System.out.print(a[i][j]);
        //         if (j < a[i].length - 1) {
        //             System.out.print(", ");
        //         }
        //     }
        //     System.out.print("]");

        //     if (i < a.length - 1) {
        //         System.out.print(", ");
        //     }
        // }
        // System.out.println("]");
    }

    public static void addMat(int[][] a, int[][] b) {
        int n = a.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = a[i][j] + b[i][j];
            }
        }
    }
}
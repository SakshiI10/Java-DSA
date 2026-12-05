// Given a square matrix mat[][], swap every element above the primary diagonal with its corresponding element below the primary diagonal. The elements on the primary diagonal remain unchanged.

// Input: mat = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Output: [[1, 4, 7], [2, 5, 8], [3, 6, 9]]

public class _7SwapingTriangles {
    public static void main(String[] args) {
        int mat[][] = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 } };
        swapTriangle(mat);
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    static void swapTriangle(int mat[][]) {
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i < j) {
                    int temp = mat[i][j];
                    mat[i][j] = mat[j][i];
                    mat[j][i] = temp;
                }
            }
        }
    }
}

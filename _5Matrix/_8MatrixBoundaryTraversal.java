// Given a matrix mat[][] . Return the boundary traversal on the matrix in a clockwise manner starting from the first row of the matrix.

// Input: mat[][] = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15,16]]
// Output: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]

import java.util.ArrayList;

public class _8MatrixBoundaryTraversal {
    public static void main(String[] args) {
        int mat[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 } };
        System.out.println(boundaryTraversal(mat));
    }

    public static ArrayList<Integer> boundaryTraversal(int mat[][]) {
        ArrayList<Integer> list = new ArrayList<>();
        // Number of rows
        int m = mat.length;   
        // Number of columns  
        int n = mat[0].length;

        for (int j = 0; j < n; j++) {
            list.add(mat[0][j]);
        }
        for (int i = 1; i < m; i++) {
            list.add(mat[i][n - 1]);
        }
        if (m > 1) {
            for (int j = n - 2; j >= 0; j--) {
                list.add(mat[m - 1][j]);
            }
        }
        if (n > 1) {
            for (int i = m - 2; i > 0; i--) {
                list.add(mat[i][0]);
            }
        }
        return list;
    }
}
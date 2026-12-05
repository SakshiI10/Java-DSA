// Given a matrix mat[][] of size n x n. Print the elements of the matrix in the snake like pattern depicted below.

// Input: n = 3, mat[][] = [[45, 48, 54], [21, 89, 87], [70, 78, 15]]
// Output: [45, 48, 54, 87, 89, 21, 70, 78, 15] 

import java.util.ArrayList;

public class _9SnakePattern {
    public static void main(String[] args) {
        int mat[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 } };
        System.out.println(snakePattern(mat));
    }

    static ArrayList<Integer> snakePattern(int matrix[][]) {
        ArrayList<Integer> list=new ArrayList<>();
        // number of rows
        int m = matrix.length;
        // number of columns
        int n = matrix[0].length;

        for (int i = 0; i < m; i++) {
            if (i % 2 == 0) {
                // Even row: Increasing column
                for (int j = 0; j < n; j++) {
                    list.add(matrix[i][j]);
                }
            } else {
                // Odd row: Decreasing column
                for (int j = n - 1; j >= 0; j--) {
                    list.add(matrix[i][j]);
                }
            }
        }
        return list;
    }
}

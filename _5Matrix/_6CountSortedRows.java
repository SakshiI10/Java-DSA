// Given a matrix mat[][], count the number of rows that are sorted either in strictly increasing order or strictly decreasing order.

// Input: mat[][] = [[1, 2, 3], [6, 5, 4], [7, 9, 8]]
// Output: 2
// Explanation: The first row is sorted in strictly increasing order while the second row is sorted in strictly decreasing order.

public class _6CountSortedRows {
    public static void main(String[] args) {
        int mat[][] = {
                { 1, 2, 3 },
                { 6, 5, 4 },
                { 7, 9, 8 } };
        int result = sortedCount(mat);
        System.out.println(result);
    }

    public static int sortedCount(int[][] mat) {
        int count=0;
        
        for (int i = 0; i < mat.length; i++) {
            boolean inc = true;
            boolean dec = true;

            for (int j = 1; j < mat[i].length; j++) {
                if (mat[i][j] <= mat[i][j - 1]) {
                    inc = false;
                }
                if (mat[i][j] >= mat[i][j - 1]) {
                    dec = false;
                }
            }
            if (inc || dec) {
                count++;
            }
        }
        return count;
    }
}

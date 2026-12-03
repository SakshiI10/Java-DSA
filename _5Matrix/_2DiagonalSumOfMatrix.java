// Given a square matrix mat[][]. Your task is to calculate the sum of its diagonals.
// Input: mat[][] = [[1, 0, 1], [0, 1, 0], [1, 0, 1]]
// Output: 6

public class _2DiagonalSumOfMatrix {
    public static void main(String[] args) {
        int mat[][] = {
                { 1, 0, 1 },
                { 0, 1, 0 },
                { 1, 0, 1 } };
        int result = diagonalSum(mat);
        System.out.println(result);
    }

    public static int diagonalSum(int[][] mat) {
        int sum = 0;

        for (int i = 0; i < mat.length; i++) {
            sum += mat[i][i];
            sum += mat[i][mat.length - 1 - i];
        }

        return sum;
    }
}

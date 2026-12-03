// Given an integer matrix mat[][], compute the sum of all its elements.
// Input: mat[][] = [[1, 0, 1], [-8, 9, -2]]
// Output: 1

public class _1SumOfMatrix {
    public static void main(String[] args) {
        int[][] mat = {
                { 1, 0, 1 },
                { -8, 9, -2 }
        };
        int result = sumOfMatrix(mat);
        System.out.println(result);
    }

    public static int sumOfMatrix(int[][] mat) {
        int sum = 0;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                sum += mat[i][j];
            }
        }

        return sum;
    }
}

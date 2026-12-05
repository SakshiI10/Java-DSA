// Given a mxn matrix, count the number of squares in the matrix.

// Input: m = 2, n = 2
// Output: 5

// Input: m = 4, n = 3
// Output: 20

public class _5SqInAMatrix {
    public static void main(String[] args) {
        int m = 2;
        int n = 2;
        System.out.println(squaresInMatrix(m, n));
    }

    public static int squaresInMatrix(int m, int n) {
        int count = 0;

        for (int i = 1; i <= Math.min(m, n); i++) {
            count += (long) (m - i + 1) * (n - i + 1);
        }

        return count;
    }
}

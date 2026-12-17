import java.util.ArrayList;

public class _39PalindromeNumInRange {
    public static void main(String[] args) {
        int m=10;
        int n=115;
        System.out.println(printPalindromes(m, n));
    }

    public static ArrayList<Integer> printPalindromes(int m, int n) {
        ArrayList<Integer> res = new ArrayList<>();

        for (int i = m; i <= n; i++) {
            int temp = i;
            int rev = 0;

            while (temp > 0) {
                int digit = temp % 10;
                rev = rev * 10 + digit;
                temp = temp / 10;
            }

            if (i == rev) {
                res.add(i);
            }
        }
        return res;
    }
}
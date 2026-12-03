// There is a table on which N balls are kept starting from index 1 to N in horizontal direction. Each ball is either of  red (denoted by 'R') or of blue (denoted by 'B') color. Any red ball which is placed on even indices and blue balls placed on odd indices is considered as wrongly placed. You need return the number of balls placed wrong on the table.

// Input:
// S = "RRBB"
// Output: 2

public class _36WrongBall {
    public static void main(String[] args) {
        String s = "RRBB";
        System.out.println(countWrongPlacedBalls(s));
    }

    public static int countWrongPlacedBalls(String s) {
        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int index = i + 1;

            if (index % 2 == 0 && s.charAt(i) == 'R') {
                count++;
            } else if (index % 2 != 0 && s.charAt(i) == 'B') {
                count++;
            }
        }

        return count;
    }
}

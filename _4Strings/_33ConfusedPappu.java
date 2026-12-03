// Pappu is confused between 6 & 9. He works in the billing department of abc company and his work is to return the remaining amount to the customers. If the actual remaining amount is given we need to find the maximum possible extra amount given by the pappu to the customers.

// Input: amount = 56
// Output: 3
// Explanation: maximum possible extra amount = 59 - 56 = 3.

public class _33ConfusedPappu {
    public static void main(String[] args) {
        int amount = 56;

        System.out.println(findDiff(amount));
    }

    public static int findDiff(int amount) {
        String str = String.valueOf(amount);
        String res = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '6') {
                res += '9';
            } else {
                res += ch;
            }
        }

        int newNum = Integer.parseInt(res);
        int diff = Math.abs(amount - newNum);
        return diff;
    }
}

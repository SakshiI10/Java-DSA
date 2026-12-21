public class _88CountADigitInArr {
    public static void main(String[] args) {
        int[] arr = { 11, 12, 13, 14, 15 };
        int k = 1;
        System.out.println(countDigitK(k, arr));
    }

    public static int countDigitK(int k, int arr[]) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];

            while (num > 0) {
                int digit = num % 10;
                if (digit == k) {
                    count++;
                }
                num = num / 10;
            }
        }
        return count;
    }
}

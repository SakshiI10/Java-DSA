// Given an array arr[] of size n, let s be the sum of all elements in the array. Find the minimum integer x present in arr[] such that s ≤ n * x.

// Input: arr[] = [1, 3, 2]
// Output: 2

public class _80MimEleMeetingAvg {
    public static void main (String[] args){
        int[] arr = {1, 3, 2};
        System.out.println(minimumInteger(arr));
    }
    public static int minimumInteger(int[] arr) {
        long sum = 0;
        for (int i : arr) {
            sum += i;
        }

        int ans = Integer.MAX_VALUE;
        for (int i : arr) {
            if (sum <= arr.length * i) {
                ans = Math.min(ans, i);
            }
        }

        return ans;
    }
}

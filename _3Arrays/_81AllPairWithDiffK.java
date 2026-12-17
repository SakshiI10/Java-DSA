// Given an array arr[] of positive integers. Find the number of pairs of integers whose absolute difference equals to a given number k.
// Note: (a, b) and (b, a) are considered the same. Also, the same numbers at different indices are considered different.

// The answer is guaranteed to fit in a 32-bit integer.

// Input: arr[] = [1, 4, 1, 4, 5], k = 3
// Output: 4

import java.util.HashMap;

public class _81AllPairWithDiffK {
    public static void main (String[] args){
        int[] arr = {1, 4, 1, 4, 5};
        int k=3;
        System.out.println(countPairs(arr, k));
    }
    static int countPairs(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int i : arr) {
            count += map.getOrDefault(i - k, 0);
            count += map.getOrDefault(i + k, 0);
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        return count;
    }
}

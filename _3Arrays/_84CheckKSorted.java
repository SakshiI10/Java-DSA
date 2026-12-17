// Given an array of n distinct elements. Check whether the given array is a k-sorted array or not. A k-sorted array is an array where each element is at most k distance away from its target position in the sorted array. 
// Input: arr[] = {3, 2, 1, 5, 6, 4}, k = 2
// Output: true

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class _84CheckKSorted {
    public static void main (String[] args){
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k=2;
        System.out.println(isKSortedArray(arr, k));
    }

    public static boolean isKSortedArray(int[] arr, int k) {
        int n = arr.length;
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        Map<Integer, Integer> position = new HashMap<>();
        for (int i = 0; i < n; i++) {
            position.put(arr[i], i);
        }

        for (int i = 0; i < n; i++) {
            int originalIndex = position.get(sorted[i]);

            if (Math.abs(originalIndex - i) > k) {
                return false;
            }
        }
        return true;
    }
}

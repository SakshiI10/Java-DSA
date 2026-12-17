// Given an increasing sequence arr, we need to find the K-th smallest missing element, taking the first element of the array as the starting point in the increasing sequence. If there is no k-th missing element then output -1.
// Input: arr[] = [1, 3, 4, 5, 7] and k = 2
// Output: 6

public class _83kthMissingInSorted {
    public static void main (String[] args){
        int[] arr = {1, 3, 4, 5, 7};
        int k=2;
        System.out.println(KthMissingElement(arr, k));
    }

    static int KthMissingElement(int arr[], int k) {
        int count = 0;

        for (int i = 1; i < arr.length; i++) {
            int missing = arr[i] - arr[i - 1] - 1;
            
            if (count + missing >= k) {
                return arr[i - 1] + (k - count);
            }
            count += missing;
        }
        return -1;
    }
}

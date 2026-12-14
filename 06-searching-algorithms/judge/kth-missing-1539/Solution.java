class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 0, high = arr.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            int missing = arr[middle] - middle - 1;
            if (missing >= k) high = middle;
            else low = middle + 1;
        }
        return k + low;
    }
}

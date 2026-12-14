import java.util.Arrays;

/** Exact judge adapter for LeetCode 350. */
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] first = nums1.clone();
        int[] second = nums2.clone();
        Arrays.sort(first);
        Arrays.sort(second);
        int[] buffer = new int[Math.min(first.length, second.length)];
        int i = 0;
        int j = 0;
        int size = 0;
        while (i < first.length && j < second.length) {
            if (first[i] < second[j]) {
                i++;
            } else if (first[i] > second[j]) {
                j++;
            } else {
                buffer[size++] = first[i];
                i++;
                j++;
            }
        }
        return Arrays.copyOf(buffer, size);
    }
}

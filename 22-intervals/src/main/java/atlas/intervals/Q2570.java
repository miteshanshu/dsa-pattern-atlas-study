package atlas.intervals;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 2570 Merge Two 2D Arrays by Summing Values: one pointer per sorted list, summing equal keys. */
public final class Q2570 {

    private Q2570() {
    }

    /** The merged key-value pairs, keys ascending, equal keys summed. */
    public static int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        List<int[]> merged = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < nums1.length || right < nums2.length) {
            if (right == nums2.length || (left < nums1.length && nums1[left][0] < nums2[right][0])) {
                merged.add(new int[] {nums1[left][0], nums1[left][1]});
                left++;
            } else if (left == nums1.length || nums2[right][0] < nums1[left][0]) {
                merged.add(new int[] {nums2[right][0], nums2[right][1]});
                right++;
            } else {
                merged.add(new int[] {nums1[left][0], nums1[left][1] + nums2[right][1]});
                left++;
                right++;
            }
        }
        return merged.toArray(new int[0][]);
    }
}

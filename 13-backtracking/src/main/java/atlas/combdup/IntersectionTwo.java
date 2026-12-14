package atlas.combdup;

import java.util.Arrays;

/** Standalone solution for problem 350: sort both arrays, then walk them together and keep every equal pair. */
public final class IntersectionTwo {
    private IntersectionTwo() { }

    public static int[] intersect(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            throw new IllegalArgumentException("both arrays are required");
        }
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

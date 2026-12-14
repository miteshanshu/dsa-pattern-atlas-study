package atlas.attoggle;

/** 2425. Bitwise XOR of All Pairings. */
public final class Q2425 {

    private Q2425() {
    }

    /** The XOR of every pairing of the two arrays, which cancels whatever appears an even number of times. */
    public static int xorAllNums(int[] nums1, int[] nums2) {
        if (nums1 == null || nums2 == null) {
            throw new IllegalArgumentException("both arrays are required");
        }
        int answer = 0;
        if (nums2.length % 2 == 1) {
            for (int value : nums1) {
                answer ^= value;
            }
        }
        if (nums1.length % 2 == 1) {
            for (int value : nums2) {
                answer ^= value;
            }
        }
        return answer;
    }
}

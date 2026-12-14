package atlas.twopointers.adapters.merge;

public final class RendezvousScore1537 {
    public int maxSum(int[] nums1, int[] nums2) {
        int i = 0, j = 0;
        long leftScore = 0, rightScore = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) leftScore += nums1[i++];
            else if (nums1[i] > nums2[j]) rightScore += nums2[j++];
            else {
                long joined = Math.max(leftScore, rightScore) + nums1[i];
                leftScore = joined;
                rightScore = joined;
                i++; j++;
            }
        }
        while (i < nums1.length) leftScore += nums1[i++];
        while (j < nums2.length) rightScore += nums2[j++];
        return (int) (Math.max(leftScore, rightScore) % 1_000_000_007L);
    }
}

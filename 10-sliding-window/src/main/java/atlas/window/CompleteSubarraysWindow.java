package atlas.window;

/** Standalone solution: count subarrays that contain every distinct value of the whole array. */
public final class CompleteSubarraysWindow {
    public int countCompleteSubarrays(int[] nums) {
        int[] freq = new int[2001];
        int need = 0;
        for (int x : nums) if (freq[x]++ == 0) need++;
        java.util.Arrays.fill(freq, 0);
        int have = 0, left = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            if (freq[nums[right]]++ == 0) have++;
            while (have == need) {
                if (--freq[nums[left++]] == 0) have--;
                total += nums.length - right;
            }
        }
        return total;
    }
}

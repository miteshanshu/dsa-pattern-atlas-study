package atlas.window;

/** Standalone solution under the official 1 <= k <= nums.length contract. */
public final class WindowMaximums {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] out = new int[n - k + 1];
        int[] ring = new int[k];
        int head = 0, size = 0;
        for (int i = 0; i < n; i++) {
            if (size > 0 && ring[head] == i - k) {
                head = (head + 1) % k;
                size--;
            }
            while (size > 0 && nums[ring[(head + size - 1) % k]] < nums[i]) size--;
            ring[(head + size) % k] = i;
            size++;
            if (i >= k - 1) out[i - k + 1] = nums[ring[head]];
        }
        return out;
    }
}

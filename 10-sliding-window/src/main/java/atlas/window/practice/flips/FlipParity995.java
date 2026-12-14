package atlas.window.practice.flips;

public final class FlipParity995 {
    public int minKBitFlips(int[] nums, int k) {
        boolean[] expires = new boolean[nums.length];
        boolean odd = false;
        int operations = 0;
        for (int i = 0; i < nums.length; i++) {
            odd ^= expires[i];
            if ((nums[i] ^ (odd ? 1 : 0)) == 0) {
                if (k > nums.length - i) return -1;
                operations++;
                odd = !odd;
                if (i + k < nums.length) expires[i + k] = !expires[i + k];
            }
        }
        return operations;
    }
}

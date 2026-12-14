package atlas.window.practice.flips;

public final class FlipRun485 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int run = 0, best = 0;
        for (int bit : nums) {
            run = bit == 1 ? run + 1 : 0;
            best = Math.max(best, run);
        }
        return best;
    }
}

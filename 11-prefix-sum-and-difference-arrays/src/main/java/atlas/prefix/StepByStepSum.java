package atlas.prefix;

/** Standalone solution: the smallest start value that keeps every running total at least 1, from the lowest prefix sum. */
public final class StepByStepSum {
    public int minStartValue(int[] nums) {
        int run = 0, lowest = 0;
        for (int v : nums) {
            run += v;
            lowest = Math.min(lowest, run);
        }
        return 1 - lowest;
    }
}

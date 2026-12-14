package atlas.removen;

/**
 * Problem 1052. The minutes the owner is already calm always count; the secret technique
 * buys the best window of the given length, so the answer is the calm total plus the largest
 * gain any window of that length can add.
 */
public final class MaxSatisfied1052 {
    private int windows;

    public int windows() {
        return windows;
    }

    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        windows = 0;
        int calm = 0;
        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                calm += customers[i];
            }
        }
        int gain = 0;
        for (int i = 0; i < minutes; i++) {
            if (grumpy[i] == 1) {
                gain += customers[i];
            }
        }
        windows = 1;
        int best = gain;
        for (int end = minutes; end < customers.length; end++) {
            if (grumpy[end] == 1) {
                gain += customers[end];
            }
            if (grumpy[end - minutes] == 1) {
                gain -= customers[end - minutes];
            }
            best = Math.max(best, gain);
            windows++;
        }
        return calm + best;
    }
}

class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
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
        int best = gain;
        for (int end = minutes; end < customers.length; end++) {
            if (grumpy[end] == 1) {
                gain += customers[end];
            }
            if (grumpy[end - minutes] == 1) {
                gain -= customers[end - minutes];
            }
            best = Math.max(best, gain);
        }
        return calm + best;
    }
}

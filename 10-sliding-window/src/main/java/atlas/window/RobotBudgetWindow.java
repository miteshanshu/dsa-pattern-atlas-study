package atlas.window;

/** Standalone solution: longest run of robots whose max charge plus length times running sum fits the budget. */
public final class RobotBudgetWindow {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        int n = chargeTimes.length;
        int[] deque = new int[n];
        int head = 0, tail = 0, left = 0, best = 0;
        long sum = 0;
        for (int right = 0; right < n; right++) {
            sum += runningCosts[right];
            while (tail > head && chargeTimes[deque[tail - 1]] <= chargeTimes[right]) tail--;
            deque[tail++] = right;
            while (left <= right && chargeTimes[deque[head]] + (long) (right - left + 1) * sum > budget) {
                sum -= runningCosts[left];
                if (deque[head] == left) head++;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}

package atlas.window;

/** Standalone solution: maximise yi + yj + xj - xi over pairs with xj - xi at most k. */
public final class PointEquationWindow {
    public int findMaxValueOfEquation(int[][] points, int k) {
        int n = points.length;
        int[] deque = new int[n];
        int head = 0, tail = 0;
        long best = Long.MIN_VALUE;
        for (int j = 0; j < n; j++) {
            while (tail > head && points[j][0] - points[deque[head]][0] > k) head++;
            if (tail > head) {
                int i = deque[head];
                best = Math.max(best, (long) points[i][1] - points[i][0] + points[j][1] + points[j][0]);
            }
            long mine = (long) points[j][1] - points[j][0];
            while (tail > head && (long) points[deque[tail - 1]][1] - points[deque[tail - 1]][0] <= mine) tail--;
            deque[tail++] = j;
        }
        return (int) best;
    }
}

package atlas.window;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

/** Standalone solution: x-sum of every window with two ordered sets of (count, value) pairs, the top x and the rest. */
public final class XSumLargeWindow {
    private final Comparator<long[]> order = (a, b) -> a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1]);
    private final TreeSet<long[]> top = new TreeSet<>(order);
    private final TreeSet<long[]> rest = new TreeSet<>(order);
    private final Map<Integer, Integer> count = new HashMap<>();
    private long sum;
    private int x;

    private void change(int value, int delta) {
        int have = count.getOrDefault(value, 0);
        if (have > 0) {
            long[] old = {have, value};
            if (top.remove(old)) sum -= have * (long) value; else rest.remove(old);
        }
        have += delta;
        if (have > 0) { count.put(value, have); rest.add(new long[] {have, value}); } else count.remove(value);
        while (top.size() < x && !rest.isEmpty()) {
            long[] e = rest.pollLast();
            top.add(e);
            sum += e[0] * e[1];
        }
        while (!rest.isEmpty() && !top.isEmpty() && order.compare(rest.last(), top.first()) > 0) {
            long[] up = rest.pollLast();
            long[] down = top.pollFirst();
            top.add(up);
            rest.add(down);
            sum += up[0] * up[1] - down[0] * down[1];
        }
    }

    public long[] findXSum(int[] nums, int k, int x) {
        this.x = x;
        long[] answer = new long[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            change(nums[i], 1);
            if (i >= k) change(nums[i - k], -1);
            if (i >= k - 1) answer[i - k + 1] = sum;
        }
        return answer;
    }
}

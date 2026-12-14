package atlas.athp;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

/** LeetCode 264. Ugly Number II. */
public final class Q264 {

    private Q264() {
    }

    /**
     * Returns the nth number whose only prime factors are two, three and five.
     *
     * <p>The reading is the row's: a min heap holds every number that has been produced but not yet
     * written out, so its front is the next number in order and is safe to write. Every number written
     * out produces three candidates, and a set drops the candidates that were produced before.</p>
     */
    public static int nthUglyNumber(int n) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        Set<Long> seen = new HashSet<>();
        heap.add(1L);
        seen.add(1L);
        long value = 1;
        for (int i = 0; i < n; i++) {
            value = heap.poll();
            for (long factor : new long[] {2, 3, 5}) {
                long next = value * factor;
                if (seen.add(next)) {
                    heap.add(next);
                }
            }
        }
        return (int) value;
    }
}

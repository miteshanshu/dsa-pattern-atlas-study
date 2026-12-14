package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 2336. Smallest Number in Infinite Set. */
public final class Q2336 {

    private final PriorityQueue<Integer> returned = new PriorityQueue<>();
    private final boolean[] waiting = new boolean[1001];
    private int next = 1;

    /** Pops the smallest value the set still holds. */
    public int popSmallest() {
        if (!returned.isEmpty()) {
            int value = returned.poll();
            waiting[value] = false;
            return value;
        }
        return next++;
    }

    /** Puts a value back, if the set does not already hold it. */
    public void addBack(int num) {
        if (num < next && !waiting[num]) {
            waiting[num] = true;
            returned.add(num);
        }
    }
}

package atlas.athp;

/** LeetCode 621. Task Scheduler. */
public final class Q621 {

    private Q621() {
    }

    /**
     * Returns the fewest CPU intervals needed to run every task when the same task must wait
     * {@code n} intervals before it runs again.
     *
     * <p>The reading is the row's: a max heap of the remaining counts gives the most frequent task
     * that is allowed right now, the cooldown queue holds the tasks that are still waiting, and an
     * interval idles only when the queue is the only thing left.</p>
     */
    public static int leastInterval(char[] tasks, int n) {
        return CooldownPlanner.byHeap(tasks, n).intervals();
    }
}

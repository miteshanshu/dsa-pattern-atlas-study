package atlas.athp;

/** LeetCode 1953. Maximum Number of Weeks for Which You Can Work. */
public final class Q1953 {

    private Q1953() {
    }

    /**
     * Returns the most weeks of work when one milestone of one project finishes each week and no
     * project may run two weeks in a row.
     *
     * <p>The reading is the row's formula without the cooldown queue: the largest project needs a
     * week of another project between any two of its weeks, so it can carry one week more than all
     * the others put together, and beyond that point the run stops with milestones left over.</p>
     */
    public static long numberOfWeeks(int[] milestones) {
        long total = 0;
        long most = 0;
        for (int milestone : milestones) {
            total += milestone;
            most = Math.max(most, milestone);
        }
        long rest = total - most;
        if (most > rest + 1) {
            return 2 * rest + 1;
        }
        return total;
    }
}

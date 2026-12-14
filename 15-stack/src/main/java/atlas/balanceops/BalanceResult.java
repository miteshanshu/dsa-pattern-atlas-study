package atlas.balanceops;

/** What a counting pass found: the additions it needs, where they go, and what it read on the way. */
public final class BalanceResult {
    private final int additions;
    private final int before;
    private final int after;
    private final int reads;
    private final int pushes;
    private final int pops;
    private final int lowestBalance;

    BalanceResult(int additions, int before, int after, int reads, int pushes, int pops, int lowestBalance) {
        this.additions = additions;
        this.before = before;
        this.after = after;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
        this.lowestBalance = lowestBalance;
    }

    /** The minimum number of characters that have to be added to balance the string. */
    public int additions() {
        return additions;
    }

    /** How many openers have to be added before the string, which is how far it dips below zero. */
    public int before() {
        return before;
    }

    /** How many closers have to be added after the string, which is the balance it ends on. */
    public int after() {
        return after;
    }

    public int reads() {
        return reads;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    /** The lowest the running balance reached, which is zero when the string never dips. */
    public int lowestBalance() {
        return lowestBalance;
    }
}

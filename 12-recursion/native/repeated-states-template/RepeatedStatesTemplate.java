/** Template: memoization of repeated states. The state is a pair of indexes, a rule says how to get the answer of a state from other states, and the table keeps each answer after the first time it is computed. The counters show how many calls were made and how many different states were solved. */
public final class RepeatedStatesTemplate {
    /** Marks a state whose answer is not known yet. It cannot be a real answer of any rule used here. */
    public static final long UNSET = Long.MIN_VALUE;

    /** How the answer of state (i, j) comes from the answers of other states, which it asks for with memo.get. */
    public interface Rule {
        long compute(int i, int j, RepeatedStatesTemplate memo);
    }

    private final long[][] table;
    private final Rule rule;
    private long calls;
    private long states;

    public RepeatedStatesTemplate(int rows, int cols, Rule rule) {
        if (rows < 1 || cols < 1 || rule == null) throw new IllegalArgumentException("rows, cols and rule are required");
        table = new long[rows][cols];
        for (long[] row : table) java.util.Arrays.fill(row, UNSET);
        this.rule = rule;
    }

    /** The answer of state (i, j): stored if it was solved before, computed by the rule and stored if not. */
    public long get(int i, int j) {
        if (i < 0 || j < 0 || i >= table.length || j >= table[0].length) throw new IllegalArgumentException("state out of range");
        calls++;
        if (table[i][j] != UNSET) return table[i][j];
        long value = rule.compute(i, j, this);
        table[i][j] = value;
        states++;
        return value;
    }

    /** Calls of get so far, including the calls that found a stored answer. */
    public long calls() { return calls; }

    /** Different states solved so far. */
    public long states() { return states; }
}

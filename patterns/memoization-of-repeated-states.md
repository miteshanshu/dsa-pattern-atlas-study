# Memoization of Repeated States

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A recursion asks about a state, and different paths of calls can reach the same state. Name the state, which is every value that the answer depends on, and keep the answer of each state in a table the first time it is computed. A later call for the same state returns the stored answer. This is correct because the answer of a call depends only on its state, so the stored answer is the answer of any later call for that state. The calls are then about the number of different states times the work that one state does. The guide [Memoization](memoization.md) shows the table on Fibonacci numbers. This guide is about choosing the state and counting the states.

## Recognition clues, uses and preconditions

Choose this when a small call tree drawn by hand shows the same state twice, or when the plain recursion is exponential and the number of different inputs is small. Counts of ways, best values over choices, and rules on a grid, an interval or an index point here. The preconditions are a state that names everything the answer depends on and nothing else, a rule that goes to smaller states, a table with room for every state that can be asked for, and an empty mark that is not a real answer. A state that includes the path of choices does not repeat, so the path has to stay out of it.

## Implementation contract

The template holds a table of rows by columns, a rule that gives the answer of a state (i, j) from other states, a method `get(i, j)` that returns the stored answer or computes and stores it, and counters of calls and of solved states. It throws `IllegalArgumentException` for a size below 1, a missing rule or a state outside the table. The empty mark is `Long.MIN_VALUE`, so a rule must not return it.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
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
```

## Cost and limits

The time is the number of different states times the work of one state, and the space is the table plus the calls that wait. The depth is the longest chain of calls from the first state to a base case, and Java keeps one frame for each, so a long chain needs a bottom-up loop or a larger stack. The table has a cell for every possible state, even for the states that are never asked for, so a sparse state space may need a map. A rule that reads something outside the state, such as a list that is changed, breaks the argument.

![Diagram: the pattern](../12-recursion/diagrams/memoization-of-repeated-states-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Name the state"] --> B
 B["Table keyed by the whole state"] --> C
 C["Ask the table first"] --> D
 D["Compute from smaller states and store"] --> E
 E["Each state is solved once"]
```

</details>

## Where it is used

The lesson [Recursion to DP](../12-recursion/notes/18-recursion-to-dp.md) walks the proof, the contract and the mistakes. Problems 1646, 120 and 312 of the practice set use an index, a cell of a triangle and an interval of balloons as the state.

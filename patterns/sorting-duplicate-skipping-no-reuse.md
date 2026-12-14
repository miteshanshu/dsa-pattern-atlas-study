# Sorting + Duplicate Skipping + No Reuse

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A search that builds answers from the positions of an input can build the same answer twice when two positions hold equal values, because positions are different even when values are not. Sorting the input puts equal values next to each other, and then one comparison at one position of the answer is enough: if the value at the current index equals the value at the index before it, and the index before it was already tried at this position, the current index would build the same answers, so it is skipped. The no reuse rule is the other half: the take branch moves past its index, so a value is used at most once and the depth of the search is the number of values.

![Diagram: Sorting, skipping and no reuse](../13-backtracking/diagrams/sorting-duplicate-skipping-no-reuse-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the input"] --> B
 B["Equal values adjacent"] --> C
 C["One take per level"] --> D
 D["Skip the repeat"] --> E
 E["Undo before returning"] --> F
 F["Count by groups"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when the answers are subsets or combinations of an input that may hold equal values, when each position may be used at most once, and when the answers must be distinct as lists of values. It also fits a problem whose search state repeats, where two choices with the same state are interchangeable and the second one can be skipped; the two load problems of the practice set are of that kind. The preconditions are that the input can be sorted, that the skip is applied at one position of the answer and not across the whole recursion, and that the answers do not depend on the order in which equal positions are used.

## Implementation contract

The template has `all(int[], int)` for every distinct combination that sums to the target with each candidate used at most once, and `count(int[], int)` for the number of those combinations without building them. A null array, more than ten candidates, a negative target or a target above forty throws `IllegalArgumentException`. The input array is copied before it is sorted, so the caller's array is never changed, and every answer is a new list.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Template: sort the candidates, then take them in order, skipping a value that was already tried
 * at the same position of the answer, and move forward after every take so no candidate is used twice.
 */
public final class CombinationSumIITemplate {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 40;
    /** The largest number of candidates the answer building accepts. */
    public static final int MAX_CANDIDATES = 10;

    private CombinationSumIITemplate() { }

    /** Every distinct combination that sums to the target, with each candidate used at most once. */
    public static List<List<Integer>> all(int[] candidates, int target) {
        if (candidates == null || candidates.length > MAX_CANDIDATES || target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("candidates are required and the target must be in range");
        }
        int[] values = candidates.clone();
        Arrays.sort(values);
        List<List<Integer>> out = new ArrayList<>();
        walk(values, target, 0, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int[] values, int target, int start, List<Integer> current, List<List<Integer>> out) {
        if (target == 0) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < values.length; i++) {
            if (i > start && values[i] == values[i - 1]) {
                continue;
            }
            if (values[i] > target) {
                break;
            }
            current.add(values[i]);
            walk(values, target - values[i], i + 1, current, out);
            current.remove(current.size() - 1);
        }
    }

    /** The number of distinct answers, counted one group of equal values at a time. */
    public static long count(int[] candidates, int target) {
        if (candidates == null || target < 0) {
            throw new IllegalArgumentException("candidates are required and the target must not be negative");
        }
        int[] values = candidates.clone();
        Arrays.sort(values);
        long[] ways = new long[target + 1];
        ways[0] = 1;
        int start = 0;
        while (start < values.length) {
            int end = start;
            while (end < values.length && values[end] == values[start]) {
                end++;
            }
            int value = values[start];
            int copies = end - start;
            long[] next = ways.clone();
            for (int take = 1; take <= copies; take++) {
                for (int amount = take * value; amount <= target; amount++) {
                    next[amount] += ways[amount - take * value];
                }
            }
            ways = next;
            start = end;
        }
        return ways[target];
    }
}
```

## Where the row uses it

The [notes page](../13-backtracking/notes/05-combination-sum-ii.md) teaches the loop form and the pick and skip form, the [invariant](../13-backtracking/explanations/combination-sum-ii-invariant.md) page argues why the skip keeps every distinct answer once, and the [ledger](../13-backtracking/worked-examples/combination-sum-ii-ledger.md) shows the skip removing one path line by line. The practice set carries the same rule into two sorted arrays and into two problems where the repeated thing is a load rather than a value.

# Reuse Elements

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

A search over a list normally moves forward after it takes an element, which is what stops the same element from being used twice. Reuse turns that rule around: the take branch passes the same index again, so the element may be taken as many times as the rest of the search allows, while the skip branch still moves forward. Every combination is then built in non-decreasing index order, so a multiset of elements is reachable by exactly one path, and a combination in a different order is never built at all.

![Diagram: Reuse Elements](../13-backtracking/diagrams/reuse-elements-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the element"] --> B
 B["Keep the same index"] --> C
 C["Skip the element"] --> D
 D["Move to the next index"] --> E
 E["Every multiset once"] --> F
 F["Depth bounded by the target"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when the statement says an element may be chosen any number of times, or when the resource being spent can come back: the bottles of the water problem come back as empties, and the digits of the digit set problem repeat inside one number. The preconditions are that the elements are processed in a fixed order, that every element has the same meaning wherever it appears, and that the search can stop as soon as it passes the limit, which needs positive values. A problem where the order of the chosen elements matters is not this pattern, because the index order would lose the permutations.

## Implementation contract

The template has `all(int[], int)` for every combination that sums to the target with reuse, `nextIndex(int, boolean)` for the single rule that separates reuse from no reuse, and `count(int[], int)` for the number of combinations without building them. A null array, a negative target or a target above 60 throws `IllegalArgumentException`, and a negative index in `nextIndex` throws as well. Every answer is a new list, so a caller may keep it after the call returns.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Template: reuse of an element inside a combination.
 * The pick branch passes the same index again, so a candidate may be taken any number of times,
 * while the skip branch always moves forward so that every multiset is built once.
 */
public final class ReuseElementsTemplate {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 60;

    private ReuseElementsTemplate() { }

    /** Every combination of the candidates that sums to the target, with every candidate usable many times. */
    public static List<List<Integer>> all(int[] candidates, int target) {
        if (candidates == null || target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("candidates are required and the target must be in range");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(candidates, target, 0, 0, new ArrayList<>(), out);
        return out;
    }

    private static void walk(int[] candidates, int target, int index, int sum, List<Integer> current, List<List<Integer>> out) {
        if (sum == target) {
            out.add(new ArrayList<>(current));
            return;
        }
        if (index == candidates.length || sum > target) {
            return;
        }
        current.add(candidates[index]);
        walk(candidates, target, index, sum + candidates[index], current, out);
        current.remove(current.size() - 1);
        walk(candidates, target, index + 1, sum, current, out);
    }

    /** The index the pick branch passes next: the same index when an element may be reused, the next one when not. */
    public static int nextIndex(int index, boolean reuse) {
        if (index < 0) {
            throw new IllegalArgumentException("index must not be negative");
        }
        return reuse ? index : index + 1;
    }

    /** The number of combinations with reuse, counted by the amount table instead of by building them. */
    public static long count(int[] candidates, int target) {
        if (candidates == null || target < 0) {
            throw new IllegalArgumentException("candidates are required and the target must not be negative");
        }
        long[] ways = new long[target + 1];
        ways[0] = 1;
        for (int candidate : candidates) {
            for (int amount = candidate; amount <= target; amount++) {
                ways[amount] += ways[amount - candidate];
            }
        }
        return ways[target];
    }
}
```

## Where the row uses it

The notes page of [Combination Sum](../13-backtracking/notes/04-combination-sum.md) walks the search with reuse, the ledger shows the take branch taking 2 three times in a row, and the practice set uses the same rule inside a bottle trade and inside a digit string. The count method is the same rule read as an amount table, which is the honest way to say how many answers the recursion would build.

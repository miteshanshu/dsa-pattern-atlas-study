# Pick or Not Pick for a target sum

[Patterns](.) | [Repository root](../README.md)

## The entry point of this row

The shared [Pick or Not Pick](pick-not-pick.md) guide states the shape once: one decision per index, a take branch and a skip branch, and the answers kept when the input has been decided. This page is the entry point for the target sum row, where the branches carry a sum and the search can stop before the input is finished.

![Diagram: Pick or Not Pick for a target sum](../13-backtracking/diagrams/pick-not-pick-combination-sum-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One index per call"] --> B
 B["Take: add and stay"] --> C
 C["Skip: move on"] --> D
 D["Sum equals target"] --> E
 E["Keep the answer"] --> F
 F["Sum passes target"] --> G
 G["Dead end"]
```

</details>

## What changes for a target sum

Two things change. The take branch adds the value of the candidate to a running sum, so the state of a call is the index and the sum together, and the recursion can stop as soon as the sum reaches the target or passes it. The other change is the reuse rule: with reuse the take branch keeps the index, and without reuse it moves to the next one, which is the difference between [Reuse Elements](reuse-elements.md) and the plain subset search.

The early stop is what keeps the tree small. A search that only stopped at the last index would walk every set of candidates, which for eight candidates is 256 paths, while the sum rule cuts a branch the moment it cannot come back, because every candidate is positive.

## When to use this row's form

Use it when the answers are combinations of a list of values that must add up to a target, when a value may be used once or many times, and when the answers are small enough to build. The limits of the lesson code, at most 8 candidates and a target up to 60, are there to keep a lesson run quick; a real problem usually allows more candidates and a larger target, and the same shape still holds with the same early stop.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Template: pick or not pick over the candidates of a target sum.
 * At one index the recursion either takes the candidate or leaves it out, and the answer is kept when the sum hits the target.
 */
public final class CombinationSumTemplate {
    /** The largest target the answer building accepts. */
    public static final int MAX_TARGET = 60;

    private CombinationSumTemplate() { }

    /** Every combination that sums to the target, with the reuse rule deciding whether an index may be taken again. */
    public static List<List<Integer>> all(int[] candidates, int target, boolean reuse) {
        if (candidates == null || target < 0 || target > MAX_TARGET) {
            throw new IllegalArgumentException("candidates are required and the target must be in range");
        }
        List<List<Integer>> out = new ArrayList<>();
        walk(candidates, target, 0, 0, new ArrayList<>(), out, reuse);
        return out;
    }

    private static void walk(int[] candidates, int target, int index, int sum, List<Integer> current, List<List<Integer>> out, boolean reuse) {
        if (sum == target) {
            out.add(new ArrayList<>(current));
            return;
        }
        if (index == candidates.length || sum > target) {
            return;
        }
        current.add(candidates[index]);
        walk(candidates, target, reuse ? index : index + 1, sum + candidates[index], current, out, reuse);
        current.remove(current.size() - 1);
        walk(candidates, target, index + 1, sum, current, out, reuse);
    }

    /** The number of combinations that sum to the target with reuse, counted without building any of them. */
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

The [notes page](../13-backtracking/notes/04-combination-sum.md) is the teaching page of the row, the [ledger](../13-backtracking/worked-examples/combination-sum-ledger.md) shows the branches of one small case, and the [practice set](../13-backtracking/problem-sets/combination-sum-practice.md) carries the same decisions into three problems.

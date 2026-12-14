# Expand-shrink is a safe-removal proof

[Chapter](../10-sliding-window/README.md) | [Repository](../README.md)

The [Variable-Size Sliding Window lesson](../10-sliding-window/notes/07-variable-size-sliding-window.md) teaches two directions. This guide is the exact source mapping for Expand-Shrink Technique. It does not overwrite the earlier [when-valid guide](monotone-valid-window.md), whose exact-sum contract is different.

## Recognition

Choose a contiguous interval, a state that can absorb and release an element, and an objective whose discarded starts have a proof. For nonnegative costs with sum at most a budget, invalidity survives extension. For shortest sum at least a positive target, sufficiency survives extension and a removed start has already seen its best possible end.

## Template implementation

This is the exact longest-budget method from [VariableCostWindow](../10-sliding-window/src/main/java/atlas/window/VariableCostWindow.java). Range, validate and longer come from that class. This excerpt is not a standalone paste. The [complete CostWindows template](../10-sliding-window/native/variable-cost-template/CostWindows.java) is standalone.

```java
public static Range longestAtMost(int[] costs, long budget) {
        validate(costs);
        Range best = new Range(0, 0, 0);
        if (budget < 0) return best;
        int left = 0;
        long sum = 0;
        for (int right = 0; right < costs.length; right++) {
            sum += costs[right];
            while (sum > budget) sum -= costs[left++];
            best = longer(best, left, right + 1, sum);
        }
        return best;
    }
```

## Prove the removal

Before removal, sum is exactly the cost of [left, right+1). If it exceeds budget, every later end for that same left has cost at least this much. The start can never become feasible. After repeated removals, left is the earliest start not ruled out. Every later start also works because removing nonnegative costs cannot increase the sum. Record the longest range ending here, then compare across all ends. Earliest-start ties are explicit.

For the opposite objective, the removal reason changes. A sufficient window starting at left has reached an end. The algorithm records that candidate before removing left. Every future end makes that same start's range longer, so it cannot improve the recorded candidate. The live post-shrink range may be invalid; it is waiting for more input.

## Work one upper-budget example

For costs [2, 0, 3, 1, 0, 4] and budget 4, begin with left 0 and sum 0. The first two insertions reach width 2 at sum 2. Adding 3 makes sum 5, so remove the first 2. The live range [1, 3) has sum 3 and ties the earlier width 2. Adding 1 then 0 reaches [1, 5), sum 4 and width 4. Equality allows both zeros to remain.

The final 4 makes sum 8. Remove positions 1, 2 and 3, with costs 0, 3 and 1, to restore sum 4 at [4, 6). The current width is 2, but the global best stays [1, 5). One expansion needed three removals. The [full ledger](../10-sliding-window/worked-examples/variable-cost-window-ledger.md) follows longest, shortest and count on the same data.

A quadratic baseline enumerates every original pair of boundaries and maintains the sum for each start. It costs O(n squared) time and O(1) live scalar state. The optimized frontier avoids reconsidering starts that can never become feasible again. This saves repeated work rather than changing the candidate set.

## Costs and limits

Each boundary advances at most n times. O(1) sum updates give O(n) scan time, plus O(n) whole-input validation. A map-based predicate needs its own operation-cost statement. Diagnostic output consumes additional space. [Count windows](../10-sliding-window/patterns/cost-counting-wedge.md) only after proving every suffix of the settled window is valid. Equality and signed values need their own arguments.

Practice [209](../10-sliding-window/solutions/variable-minimum-sum-209.md) and [1004](../10-sliding-window/solutions/variable-zero-budget-1004.md), then use [862](../10-sliding-window/solutions/variable-signed-shortest-862.md) to explain the boundary where one cost window fails. These examples do not complete later source occurrences.

## Visual explanation

![Diagram: Expand-shrink is a safe-removal proof](../10-sliding-window/diagrams/expand-shrink-technique.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Select an original contiguous interval"] --> B["Choose one objective and its discard proof"]
 B --> C["Upper budget: future costs cannot repair excess"]
 C --> D["Alternative lower target: start got its earliest sufficient end"]
 D --> E["Move left with its matching state update"]
 E --> F["Measure before or after repair according to that objective"]
```

</details>

[Editable diagram source](../10-sliding-window/diagrams/expand-shrink-technique.mmd).

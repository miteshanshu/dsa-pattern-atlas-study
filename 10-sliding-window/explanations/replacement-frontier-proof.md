# Why the replacement frontier never moves backward

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Prove the cost before the movement

A width-w range contains counts fA through fZ. Converting everything to target T keeps its fT positions and must change every other one. Each change affects one position, so at least w-fT operations are necessary. Changing precisely those positions is sufficient. Minimize over targets and the exact cost becomes `w-max(fA, ..., fZ)`. Tied modes give the same minimum count, so choosing the first alphabetic mode only makes output deterministic.

The rule is at most k edits. Once a range is uniform, spare budget does not force extra changes. This is why empty input can have a sensible zero-length result and why a budget larger than the input is accepted by the library.

![Diagram: Why the replacement frontier never moves backward](../diagrams/replacement-frontier-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Exact cost d equals width minus mode] --> B[Extension changes d by zero or one]
 B --> C[An invalid start stays invalid]
 C --> D[Left may retire that start forever]
 D --> E[Removal changes d by zero or minus one]
 E --> F[Repair reaches earliest feasible start]
 F --> G[Best over all ends is globally optimal]
```

</details>

[Editable diagram](../diagrams/replacement-frontier-proof.mmd).

## Extension and removal have different inequalities

Append one unit. Width becomes w+1, while the maximum becomes either f or f+1. The new deficit is either d+1 or d. It cannot be less than d. For a fixed start, once the budget is exceeded, every later end is also invalid.

Remove one unit. Width becomes w-1. The maximum becomes f or f-1, because removing one occurrence can lower the largest count by at most one. The new deficit is d-1 or d. It cannot be greater. Shrinking eventually reaches a one-letter range with deficit 0 under any nonnegative budget.

This proves a monotone feasible-start frontier. For one fixed end, all valid starts form a suffix of possible starts. Across increasing ends, the earliest valid start never moves backward. It does not prove that a single removal always suffices. Equal deficits can persist through several removals.

## State accuracy is a separate invariant

At each add or remove, exactly the affected live letter's counter changes. Therefore counts sum to `end-left` and contain exactly the multiplicities of `[left, end)`. A scan of all 26 counts chooses the true maximum. Recomputing after every removal is necessary for this particular invariant.

After the while loop, deficit is at most k, so the scored range is feasible. Before the first iteration left is 0. Each later discarded start was explicitly too expensive at the moment it was removed. By extension monotonicity, it remains invalid at every later end. Hence the final left is the earliest feasible start for the current end, not merely some feasible start. The independent validator checks that reattaching the immediately previous position exceeds the budget whenever left>0.

## Completeness and tie order

Take any optimal nonempty range `[a, b)`. At endb, the scanner cannot have passed a. Passing a would require it to be invalid at an earlier or equal end, contradicting extension monotonicity and its feasibility at b. Thus live left<=a. Since the scanner's range ends at b, its width is at least the optimum. Feasibility prevents it from being larger than the optimum. Recording the best length therefore finds the correct global length.

The scanner observes ends in increasing order. For a fixed width, earlier end means earlier start. The explicit comparator chooses longer width, then smaller start, so the contract remains obvious and is shared with fixed-target enumeration, whose targets are visited in a different order. Plan target tie-breaking happens only after range selection. It must not replace the earliest-start rule.

## The target-first derivation reaches the same answer

For a fixed target, mismatches are a sum of 0 or 1 contributions. Extension cannot decrease that sum and removal cannot increase it. A two-pointer scan finds the longest range for that target. Every feasible uniformization has some target in A-Z, so taking the best over 26 target scans is complete. Conversely, every scored target-specific range has an actual edit plan, so no invalid width is introduced.

The combined histogram version avoids 26 passes over the string but still scans 26 counters per repair. Both have O(26 n) time. The improvement is how state is shared, not a false asymptotic separation under an alphabet fixed at 26.

## Read the boundaries honestly

The quadratic reference's running maximum is exact because its inner range only grows. The historical length method's maximum can become stale because its range also removes positions. These are different update conditions even when both use a max assignment on addition. [The comparison](../comparisons/replacement-frontier-versus-historical.md) supplies the length-only proof.

The source contract is uppercase unit-cost replacements. The proof does not authorize weighted costs, arbitrary target constraints, Unicode grapheme offsets or swaps. For those changes I must derive a new exact cost and recheck both monotonicities before preserving the same movement.

Revision question: why is reattaching one preceding position enough to check earliest validity for a fixed end? Removing positions cannot increase cost. If any earlier start were valid, all starts between it and the retained start would also be valid, including the immediate predecessor. The independent check uses this contrapositive.

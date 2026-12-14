# Why the feasible start never moves backward

[Sliding Window](../README.md) | [Repository root](../../README.md)

## A monotone boundary, not a lucky loop

For fixed right r, define cost(l,r) as the number of zeros in [l,r+1). Removing the first bit cannot increase this cost. Therefore feasible starts form a suffix of positions 0 through r+1. The empty start r+1 is always affordable, so repair always terminates even when k is zero and the newly read bit is zero.

Assume left was the earliest feasible start for the previous right. Every smaller start was already invalid. Appending a new bit never reduces zero count, so those earlier starts remain invalid. Start repair at the old left and move only until the count is affordable. Any start crossed during repair was invalid at this same right. The first surviving left is thus the earliest feasible start, not merely some feasible start.

For this right, any later start gives a shorter range. It cannot beat the repaired range ending here. Taking the longest repaired range across every right therefore finds a global optimum. Updating only on strict length improvement preserves earliest start, because equal-length candidates encountered at later right endpoints also have later starts.

## What the state means

zeros is always the exact count in the current [left,right+1), including during repair. Validity is guaranteed only after the while loop. best is the earliest-start optimum among the repaired candidates already examined. These are separate statements. A temporarily invalid current range does not invalidate the historical best.

For the demo's right 5, left 0 gives [1,0,1,1,0,0] with three zeros. Removing index 0 changes no zero count. Removing index 1 drops it to two. The repaired left is 2. Setting left directly to right, decrementing zeros for every removed bit, or shrinking once would discard the meaning of the state.

## Work accounting and limits

Right advances n times. Left never moves backward and advances at most n times in total. An iteration may remove many bits, but the sum of all removals is bounded by n. No balanced tree or frequency map is needed for a binary invalid count. The scan is Theta(n), with O(1) scalar state beyond the checked snapshot and optional diagnostics.

This proof requires nonnegative local costs. Signed rewards with cancellation can make an invalid range become valid later, breaking permanent retirement. An operation that toggles several bits together does not have independent zero cost either. Read the [operation comparison](../comparisons/flips-budget-versus-deletion-and-parity.md), then verify each of the ten [ledger states](../worked-examples/flips-frontier-and-plan-ledger.md).

If asked in an interview why the pointer never moves back, I would say that appending cannot rescue any start already rejected for too many zeros. That is the condition supporting the pointer direction, not the word subarray alone.

## Visual reasoning

![Diagram: Why the feasible start never moves backward](../diagrams/flips-feasible-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Smaller starts already exceed budget"] --> B["Appending cannot lower their zero count"]
B --> C["They remain rejected"]
C --> D["Remove from old left while invalid"]
D --> E["First affordable start = earliest feasible start"]
E --> F["Longest feasible range for this right"]
```

</details>

The [editable diagram](../diagrams/flips-feasible-frontier.mmd) and [SVG export](../diagrams/flips-feasible-frontier.svg) keep this argument separate from the other guides.

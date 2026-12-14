# Binary search the first sufficient prefix difference

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Turn a range into two boundaries

Let prefix[0]=0 and prefix[j] be the sum of the first j values. The sum of [start, end) is prefix[end]-prefix[start], and its length is end-start. The zero prefix represents a start at index zero. It is not an input value.

For nonnegative input, prefix is nondecreasing. With zeros, repeated totals are normal. For a fixed start, search the first end in [start+1, n] whose difference reaches target. The start+1 lower bound enforces nonempty output even for target zero. An arbitrary equal match from Arrays.binarySearch would not guarantee the earliest end.

## Maintain the boundary invariant

Use lo=start+1 and hi=n. While lo<hi, mid is lo+(hi-lo)/2. If prefix[mid]-prefix[start] >= target, every later end also passes and the first passing end is no later than mid, so set hi=mid. Otherwise every end through mid fails, so set lo=mid+1. The interval shrinks until one candidate remains.

This closed search interval deliberately does not promise that a passing end exists. Check the final difference before using it. If the entire suffix is insufficient, lo ends at n and its difference still fails. Do not confuse this with an insertion-point search returning n+1.

## Arithmetic and cost

Do not rewrite the comparison as prefix[mid] >= prefix[start]+target. The right addition can overflow for a huge long target even though every actual subarray sum fits long. Subtracting two nonnegative ordered prefixes gives a real range total, bounded by the full input sum.

The prefix build takes Theta(n) time and O(n) storage. Each of n starts performs at most O(log(n+1)) comparisons. Worst-case total is O(n log(n+1)); validation, snapshot and prefixes use O(n) space. Tiny suffixes need fewer comparisons. The direct [frontier scan](target-first-feasible-frontier.md) removes repeated boundary searches and needs no prefix array beyond its checked snapshot.

Test repeated prefixes, unreachable target, target zero, first/last one-item answers and two Integer.MAX_VALUE values. [The core](../src/main/java/atlas/window/MinimumTargetWindow.java) implements this exact interval and final check.

## Visual explanation

![Diagram: Binary search the first sufficient prefix difference](../diagrams/target-prefix-lower-bound.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build prefix zero and nondecreasing totals"] --> B
 B["For each start, lo is start plus one"] --> C
 C["Compare prefix mid minus prefix start"] --> D
 D["Passing moves hi to mid"] --> E
 E["Failing moves lo past mid"] --> F
 F["Check final difference before recording range"]
```

</details>

[Diagram source](../diagrams/target-prefix-lower-bound.mmd) | [Sliding Window](../README.md)

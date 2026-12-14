# Follow every sufficient start

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Input and boundaries

The actual Java demo uses [0, 2, 0, 3, 1, 0, 4], target 4 and half-open boundaries. Before right reaches index 3, the running sums 0, 2, 2 are insufficient. Adding 3 makes [0, 4) sum 5. The trace records every sufficient candidate before removal, including candidates that do not improve the best.

1. [0, 4), sum 5, length 4. It is the first answer. Remove the leading 0, so sum stays 5.
2. [1, 4), sum 5, length 3. It improves. Remove 2 and sum becomes 3, so stop shrinking.
3. Add index 4 value 1. [2, 5), sum 4, length 3. It ties the current length but starts later, so keep the earlier answer. Remove 0 and sum stays 4.
4. [3, 5), sum 4, length 2. It improves. Remove 3 and sum becomes 1.
5. Add index 5 value 0, then index 6 value 4. [4, 7), sum 5, length 3. It does not improve. Remove 1 and sum becomes 4.
6. [5, 7), sum 4, length 2. It ties the best but starts later. Remove 0 and sum remains 4.
7. [6, 7), sum 4, length 1. It improves. Remove 4, leaving an empty sum 0 and no further nonempty candidate.

The final range is [6, 7), sum 4. Seven inputs were inspected and seven starts retired. A cap of two would retain only the first two Candidate records but still return the same final range and total candidate count 7. No execution stops after the cap.

## Why zeros matter

Removing 0 does not change sufficiency, but it shortens the range. A single if removal would miss [1, 4) at right 3 and [3, 5) at right 4. A prefix array is nondecreasing rather than strictly increasing: [0, 0, 2, 2, 5, 6, 6, 10]. For start 2, target 4, the first sufficient exclusive end is 5 because prefix 5-prefix 2=4.

## Alternative-method agreement

For every start, prefix lower-bound finds its first sufficient end. The minimum among those candidates is [6, 7). Width feasibility finds width 7 feasible, then tests smaller widths until width 1 is the first feasible size; its final ascending-start scan returns index 6. The independent pair baseline finds the same range without using either monotone argument.

The demo also prints target 0 over [0, 0] as [0, 1), sum 0. It prints Optional.empty for Long.MAX_VALUE on the seven-item input, including the prefix method that never computes prefix+target. Its width search returns the same [6, 7) result. [Actual source](../src/main/java/atlas/window/MinimumTargetWindowDemo.java) is runnable from the repository root with Java 17.

## Check the proof while tracing

At each retirement, point to the sufficient range just recorded. At each stop, point to nonnegative removals that cannot repair the insufficient remainder. Those are the reasons starts can be forgotten. A correct sum alone does not prove that the left pointer may advance. See [the frontier proof](../patterns/target-first-feasible-frontier.md).

## Visual explanation

![Diagram: Follow every sufficient start](../diagrams/target-sum-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Right index 3 creates sum 5"] --> B
 B["Record starts 0 and 1, then stop at sum 3"] --> C
 C["Right index 4 creates sum 4"] --> D
 D["Record starts 2 and 3, shortest length 2"] --> E
 E["Right index 6 permits starts 4, 5, 6"] --> F
 F["Final start 6 gives one-item optimum"]
```

</details>

[Diagram source](../diagrams/target-sum-ledger.mmd) | [Sliding Window](../README.md)

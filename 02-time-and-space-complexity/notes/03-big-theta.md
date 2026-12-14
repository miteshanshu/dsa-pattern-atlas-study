# Big Theta

## Central idea

Big Theta means matching upper and lower growth bounds. I use it when the analysis establishes both directions for the same cost function, rather than only a safe ceiling.

## Why this concept exists

A tight bound separates an unavoidable growth rate from a loose description. The complete occurrence counter is a clear example because it tests every input value, whether or not that value matches.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

T(n)=Theta(g(n)) means there are c1,c2>0 and n0 such that c1*g(n)<=T(n)<=c2*g(n) for every n>=n0. Both inequalities refer to one function. A worst-case upper bound and an unrelated best-case lower bound do not form a tight bound for either case.

### Tight Bound Analysis

The counter below has exactly n equality tests. For n>=1, n<=C(n)<=n immediately gives Theta(n) for that operation count. Setup, iteration control and return add work within constant multiples of n, so the full runtime is also Theta(n) for growing n in the fixed-width model.

The output count can be zero, n or anything between them. That variability does not change how many cells are visited. This is why I distinguish a returned quantity from the cost of computing it.

Unlike a membership query, counting all occurrences cannot stop at the first match. An unread position could change the exact answer. Without a maintained summary or another stronger contract, the whole arbitrary array must be inspected.

## Visual explanation

![Diagram: 03 big theta](../diagrams/03-big-theta.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["n = 4; every value is tested"] --> B["lower count bound: 4"]
 A --> C["upper count bound: 4"]
 B --> D["same cost function: Theta(n)"]
 C --> D
```

</details>

[Editable source](../diagrams/03-big-theta.mmd).

## Brute-force and improved approaches

The direct one-pass reduction is already asymptotically optimal under the exact-count, unindexed-array contract. Sorting first adds work and is unnecessary for a single target count. Repeated queries can justify a frequency index, but construction and memory then belong in the comparison.

## Step-by-step working

On [3,3,8,3] with target 3, matches becomes 1,2,2,3. Four comparisons are made. On [8,8,8,8], the returned count is zero but the same four comparisons occur.

## Java implementation

```java
  public static int countMatches(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    int matches = 0;
    for (int value : values) if (value == target) matches++;
    return matches;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| visited value | matches | equality tests so far |
|---|---|---|
| 3 | 1 | 1 |
| 3 | 2 | 2 |
| 8 | 2 | 3 |
| 3 | 3 | 4 |

## Complexity analysis

For n>=1 the runtime is Theta(n) for best and worst input values. Including the empty boundary uniformly gives Theta(n+1). Auxiliary space is O(1). Neither a large matching count nor a zero answer adds output-sized storage.

## Problem-solving patterns

### Tight Bound Analysis

Tight Bound Analysis combines a proven upper bound with a matching lower bound. It does not turn an asymptotic statement into an exact machine-time formula. [Detailed guide](../../patterns/tight-bound-analysis.md).

## Edge cases

Empty input returns zero. All matching values return n, which fits int because the array length fits int. Negative targets and duplicate elements are handled by the same equality test. Null is rejected.

## Common mistakes

Do not stop after the first match when the contract asks for a count. Do not assume a changing accumulator makes runtime input-dependent. If the loop body changes to variable-cost arithmetic, revisit the unit-cost model.

## Practice problems

### Easy

- [Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/). Use the [increasing hints and original solution](../../problem-sets/running-sum.md) to connect this note's reasoning to a concrete input/output contract.

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/). Use the [increasing hints and original solution](../../problem-sets/contains-duplicate.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Use the same function on both sides of a Theta proof. Explain why every item is visited and why no more than a constant amount of work happens per visit.

## Interview questions

Why is the complete counter tight linear even when it returns zero? What changes if a frequency index already exists? Why is O(n²) weaker than Theta(n) here?

## Related concepts

[Big Omega](02-big-omega.md) | [Best, Average & Worst Case](04-best-average-and-worst-case.md)

[Topic index](../README.md) | [Repository root](../../README.md)

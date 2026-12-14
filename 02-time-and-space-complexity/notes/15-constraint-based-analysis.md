# Constraint-Based Analysis

## Central idea

Constraints help choose an approach before implementation. I translate the largest permitted input into candidate work and memory, then check whether the method still satisfies the exact output contract.

## Why this concept exists

A correct quadratic baseline may be excellent for a small test oracle and unsuitable for the final input range. Growth estimates expose that gap without pretending there is a universal number of Java operations that always fit a time limit.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Choosing Algorithms Based on Input Size and Time Limits

Read maximum sizes, value ranges, number of test cases, total-size constraints, output requirements and memory limits together. A per-case maximum is not the same as a bound on the sum of sizes across all cases.

For unordered pairs, n(n-1)/2 gives a useful exact candidate count. At n=1000 it is 499500. At n=100000 it is 4,999,950,000. The formula estimates a pair loop's work; it does not solve an arbitrary pair predicate without visiting the relevant values.

Compare complete workflows. A hash-based duplicate check has expected linear time under the hash-table model and potentially linear storage. A preserved-input sorting approach takes O(n log n) worst-case sorting time and an input-sized copy. An in-place sort saves that copy only if mutation is allowed.

Output can settle the decision first. Subsets require 2^n rows and, for n>=1, n*2^(n-1) stored entries in this representation. Permutations require n! rows of length n. An algorithm cannot explicitly return huge output while claiming a small total runtime and memory footprint.

Use measurements to compare surviving implementations on the actual environment. JVM warm-up, allocation, I/O and data shape affect duration. A fixed slogan such as a particular number of operations per second is not a proof that a limit will pass.

## Visual explanation

![Diagram: 15 constraint based analysis](../diagrams/15-constraint-based-analysis.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["read bounds and exact output"] --> B["count candidates and storage"]
 B --> C["check required ordering and<br/>mutation"]
 C --> D["select and prove a valid pattern"]
 D --> E["test small oracle and largest<br/>practical cases"]
```

</details>

[Editable source](../diagrams/15-constraint-based-analysis.mmd).

## Brute-force and improved approaches

Start with an independently understandable baseline and keep it for small-input differential tests. Then use problem structure to choose hashing, sorting, ordered elimination or another justified method. Never silently change exact search into approximation or all-answers output into count-only output.

## Step-by-step working

Suppose an index-pair task allows n=100000. The direct baseline has almost five billion candidate pairs. Check whether the predicate admits complement lookup or sorted elimination. If original indices matter, account for how those alternatives preserve them.

## Java implementation

```java
  public static long pairCountFormula(int n) {
    requireNonnegative(n);
    return (long) n * (n - 1L) / 2;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| check | question | effect |
|---|---|---|
| work | how many candidates? | reject excessive growth |
| storage | copies, boxes, stack, output? | compare with actual limit |
| contract | mutation and original indices? | reject invalid methods |
| validation | oracle and boundary tests? | check right answers, not just speed |

## Complexity analysis

The estimator formula is Theta(1) fixed-width work. The algorithm being estimated has its own bound. Sum costs across cases: for quadratic cases, sum n_i² rather than blindly substituting the largest n once. Report preprocessing, output and peak memory as well as the main loop.

## Problem-solving patterns

### Choosing Algorithms Based on Input Size and Time Limits

Choosing Algorithms Based on Input Size and Time Limits is an evidence-based filter. It combines valid asymptotic bounds, actual constraints and the required output rather than memorised pass/fail thresholds. [Detailed guide](../../patterns/constraint-based-analysis.md).

## Edge cases

Include the smallest inputs and largest permitted values. Test integer-overflow boundaries separately from large allocations. Recursive depth can fail before heap limits do. A memory estimate for int arrays does not cover boxed lists and object overhead.

## Common mistakes

Do not use benchmark speed as a correctness proof. Do not exclude parsing, cloning or output formatting from an end-to-end budget. A count formula is not a shortcut for listing all counted objects.

## Practice problems

### Easy

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/). Use the [increasing hints and original solution](../../problem-sets/contains-duplicate.md) to connect this note's reasoning to a concrete input/output contract.

### Medium

- [Sort an Array](https://leetcode.com/problems/sort-an-array/). Use the [increasing hints and original solution](../../problem-sets/sort-an-array.md) to connect this note's reasoning to a concrete input/output contract.

- [Subsets](https://leetcode.com/problems/subsets/). Use the [increasing hints and original solution](../../problem-sets/subsets.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Read all constraints, estimate complete work and storage, preserve the contract, then validate the selected implementation. Reconsider the algorithm when no honest estimate fits.

## Interview questions

How does a bound on total test-case size change the estimate? Why is expected hashing different from deterministic worst-case sorting? When does output size rule out the requested enumeration by itself?

## Related concepts

[Space Complexity](14-space-complexity.md)

[Topic index](../README.md) | [Repository root](../../README.md)

# Big O Notation

## Central idea

Big O gives a growth ceiling for a cost function. I first name the work being counted. Saying an algorithm is O(n) means little until n and the cost are clear.

## Why this concept exists

An exact duration depends on the machine and environment. A growth bound lets me reason about how work changes with larger inputs without claiming that every operation takes the same number of nanoseconds.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Upper Bound Analysis

For nonnegative costs T and g, T(n)=O(g(n)) means there are constants c>0 and n0 such that T(n)<=c*g(n) for every n>=n0. The constants cannot be chosen again for each n. For example, 3n+7<=10n for n>=1, so 3n+7 is O(n).

Choose the input case separately. T_worst, T_best and an expected cost can each have a Big O bound. Big O does not mean worst case by definition. An O(n) function is also O(n²), but the looser statement hides useful information.

### Dominant Term Analysis

Count all phases before simplifying. If a method makes a linear setup pass and then enumerates all unordered pairs, its cost has a quadratic term plus smaller terms. For a nonnegative polynomial, the highest-degree nonzero term controls eventual growth. With independent sizes n and m, keep both unless the input contract relates them.

The example below returns an operation count with the search result. It illustrates why an early exit can make one input cheap while the worst-case ceiling still grows with the whole array. The returned comparison count measures equality tests only, not every loop instruction.

## Visual explanation

![Diagram: 01 big o notation](../diagrams/01-big-o-notation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["4 values; target 9"] --> B["test indices 0 then 1"]
 B --> C["index 2 matches; count 3"]
 C --> D["no fifth test is possible"]
 D --> E["comparison ceiling is n"]
```

</details>

[Editable source](../diagrams/01-big-o-notation.mmd).

## Brute-force and improved approaches

Notation does not optimise code. A linear scan is a useful baseline. Binary search improves queries only after a sorted-order contract exists; sorting an unsorted input first has its own cost. A correct analysis keeps that preprocessing visible.

## Step-by-step working

For values [6,2,9,4], target 9 is found at index 2 after three equality tests. Target 7 is absent and needs four. Every iteration consumes one previously unvisited index, proving a ceiling of n tests.

## Java implementation

```java
  public static ScanResult findFirst(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++) {
      if (values[i] == target) return new ScanResult(i, i + 1);
    }
    return new ScanResult(-1, values.length);
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| i | value | outcome for target 9 |
|---|---|---|
| 0 | 6 | continue; 1 test |
| 1 | 2 | continue; 2 tests |
| 2 | 9 | return index 2; 3 tests |

## Complexity analysis

Worst-case time is O(n+1), normally written O(n) for n>=1. The equality count is at most n and a missing target attains n. Local index state and the result record use O(1) auxiliary storage. Input storage is not newly allocated.

## Problem-solving patterns

### Upper Bound Analysis

Upper Bound Analysis bounds the chosen cost on every sufficiently large input size, under an explicit case and model. [Detailed guide](../../patterns/upper-bound-analysis.md).

### Dominant Term Analysis

Dominant Term Analysis simplifies an already-derived sum; it cannot replace counting the work. [Detailed guide](../../patterns/dominant-term-analysis.md).

## Edge cases

Empty input returns (-1,0). A front match uses one test. Duplicates return the first matching index. Negative values need no special search rule. Null is rejected before traversal.

## Common mistakes

Do not describe the returned index as a work count. Do not infer worst-case O(1) from one immediate match. An expensive predicate or repeated copy inside the loop would change the cost model.

## Practice problems

### Easy

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/). Use the [increasing hints and original solution](../../problem-sets/contains-duplicate.md) to connect this note's reasoning to a concrete input/output contract.

### Medium

- [Sort an Array](https://leetcode.com/problems/sort-an-array/). Use the [increasing hints and original solution](../../problem-sets/sort-an-array.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Name the function, size, case and model. Prove a ceiling from the state transitions. Simplify only after counting.

## Interview questions

Why is O(n²) true but less useful for this scan? Can Big O describe a best-case function? What extra work would checking sortedness add to a binary-search wrapper?

## Related concepts

[Big Omega](02-big-omega.md)

[Topic index](../README.md) | [Repository root](../../README.md)

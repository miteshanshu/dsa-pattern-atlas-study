# Big Omega

## Central idea

Big Omega gives a growth floor for a chosen cost function. It does not mean best case, and it does not automatically prove that every possible algorithm has the same lower bound.

## Why this concept exists

An upper bound alone can be loose. A matching lower bound shows that the chosen algorithm really needs that order of work on the input case being analysed. Problem-wide lower bounds can also explain when a proposed speedup needs stronger assumptions.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

For nonnegative T and g, T(n)=Omega(g(n)) means there are constants c>0 and n0 with T(n)>=c*g(n) for every n>=n0. The function T still needs a case label. The first-match scan has worst-case Omega(n), although its best case on nonempty input is Theta(1).

### Lower Bound Analysis

Use an infinite family of increasingly large hard inputs, not one large example. With n zeros and target 1, this scan performs n equality tests. That proves a linear lower bound for its worst-case comparison-count function.

A problem-wide argument needs more. For exact deterministic membership on an unstructured array without preprocessing, suppose an algorithm leaves one position unread. Two inputs can agree on every observed cell but differ at that position, making the target absent in one and present in the other. The algorithm cannot distinguish them. The model and absence of an index are part of the argument.

A sorted array changes what one observation tells us. Binary search can discard many unread positions because order rules them out. That does not contradict the lower bound for an unstructured, unindexed input.

## Visual explanation

![Diagram: 02 big omega](../diagrams/02-big-omega.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["target 1; first 3 reads are 0"] --> B["one unread cell remains"]
 B --> C["0 means absent"]
 B --> D["1 means present"]
 C --> E["must distinguish the final cell"]
 D --> E
```

</details>

[Editable source](../diagrams/02-big-omega.mmd).

## Brute-force and improved approaches

The straightforward absent-target scan supplies a matching hard family. A better data contract can permit faster queries, but there is no free conversion from an arbitrary array into a trusted sorted array or lookup index. Include construction and retained memory when comparing workflows.

## Step-by-step working

Search [0,0,0,0] for 1. After checking the first three positions, the last position could still contain the only 1. The fourth read is necessary to certify absence under this contract.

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

| observed positions | possible unread value | can absence be certified? |
|---|---|---|
| 0,1,2 | 0 or 1 at index 3 | no |
| 0,1,2,3 | every value is 0 | yes |

## Complexity analysis

Worst-case equality count is at least n and at most n, so the scan is Theta(n) in that case. Best-case time is Theta(1) for nonempty input with an initial match. Auxiliary storage is O(1), independent of these input-case differences.

## Problem-solving patterns

### Lower Bound Analysis

Lower Bound Analysis identifies necessary work for the exact cost function and model. An implementation witness and an all-algorithms impossibility argument are different claims. [Detailed guide](../../patterns/lower-bound-analysis.md).

## Edge cases

The n=0 case needs no equality test but still has constant setup. A front match is not a counterexample to a worst-case lower bound. Duplicate values do not create trusted information about unread positions.

## Common mistakes

Do not write that Omega(n) means every input takes n steps. Do not apply a comparison-sorting lower bound to integer-domain algorithms without checking its model. Output-size lower bounds also depend on whether explicit output is required.

## Practice problems

### Easy

- [Binary Search](https://leetcode.com/problems/binary-search/). Use the [increasing hints and original solution](../../problem-sets/binary-search.md) to connect this note's reasoning to a concrete input/output contract.

### Medium

- [Sort an Array](https://leetcode.com/problems/sort-an-array/). Use the [increasing hints and original solution](../../problem-sets/sort-an-array.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

A lower bound needs a function, case and model. Explain the hard input family or necessary information. Stronger preprocessing assumptions may change query bounds.

## Interview questions

What exactly does the absent-target family prove? Why does sorting invalidate the unstructured-query argument? How would a required output of k explicit items supply an Omega(k) lower bound?

## Related concepts

[Big O Notation](01-big-o-notation.md) | [Big Theta](03-big-theta.md)

[Topic index](../README.md) | [Repository root](../../README.md)

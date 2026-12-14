# Quadratic Complexity O(n²)

## Central idea

Quadratic pair enumeration appears when each position must be considered with many other positions. The count depends on the legal pairs, not simply on seeing two loop keywords.

## Why this concept exists

A direct pair baseline makes correctness and candidate coverage easy to check. It is useful on small inputs and as a test oracle, even when a faster final solution is required.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Nested Loops

If both loops independently visit all n positions, they execute n² bodies. If the inner loop starts at i+1, the row lengths are n-1,n-2,...,0 and the count is n(n-1)/2. Both are quadratic for growing n, but they represent different candidate spaces.

Two nested loops are not always quadratic. An outer loop with a fixed five-step inner loop is linear. An inner pointer that only moves forward across the whole run can also have linear total movement. Count executions from actual bounds and state changes.

### Pair Enumeration

For unordered pairs of distinct indices, require i<j. Every legal pair has a unique smaller and larger index, so this covers each pair once without self-pairs or reversed duplicates. Duplicate values still occupy distinct indices and can create several valid index pairs.

The demonstration counts visits rather than adding values. For a pair-sum predicate, promote before adding two ints so overflow does not change which pair is considered a match.

## Visual explanation

![Diagram: 09 quadratic complexity o n](../diagrams/09-quadratic-complexity-o-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["i 0: pairs 01,02,03"] --> B["i 1: pairs 12,13"]
 B --> C["i 2: pair 23"]
 C --> D["six unordered pairs; no<br/>self-pairs"]
```

</details>

[Editable source](../diagrams/09-quadratic-complexity-o-n.mmd).

## Brute-force and improved approaches

The baseline visits every unordered pair and can check any pair predicate. Hashing can help complement lookup, and sorting plus two-pointer elimination can help when ordered values support safe discards. Those alternatives need their own conditions and may change memory or original-index handling.

## Step-by-step working

For n=4, i=0 pairs with 1,2,3; i=1 pairs with 2,3; i=2 pairs with 3. This gives six pairs. Using j=0 on every row would produce self-pairs and reversed duplicates.

## Java implementation

```java
  public static long pairLoopCount(int n) {
    requireNonnegative(n);
    long visits = 0;
    for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) visits++;
    return visits;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/BoundPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| i | legal j values | visits |
|---|---|---|
| 0 | 1,2,3 | 3 |
| 1 | 2,3 | 2 |
| 2 | 3 | 1 |
| 3 | none | 0 |

## Complexity analysis

The explicit pair loop takes Theta(n²) runtime for growing n and O(1) auxiliary storage. Returning a list of all pairs would add Theta(n²) output storage. A formula can return the number of unfiltered pairs in O(1), but cannot replace arbitrary pair testing.

## Problem-solving patterns

### Nested Loops

Nested Loops require an execution count, not an automatic multiplication of loop names. [Detailed guide](../../patterns/nested-enumeration.md).

### Pair Enumeration

Pair Enumeration starts with the contract for ordered/unordered pairs, indices/values and allowed self-pairs. [Detailed guide](../../patterns/nested-enumeration.md).

## Edge cases

n=0 and n=1 have zero pairs. Negative n is rejected. The count uses long. Three equal values still create three distinct index pairs; deduplicating values would answer a different question.

## Common mistakes

Do not begin j at i when self-pairs are forbidden. Do not return only distinct value pairs when index multiplicity matters. Avoid int overflow in both counts and value-sum predicates.

## Practice problems

### Easy

- [Two Sum](https://leetcode.com/problems/two-sum/). Use the [increasing hints and original solution](../../problem-sets/two-sum.md) to connect this note's reasoning to a concrete input/output contract.

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/). Use the [increasing hints and original solution](../../problem-sets/contains-duplicate.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Define the candidate space, prove coverage and uniqueness, then sum actual visits. Nested syntax alone does not determine complexity.

## Interview questions

Why is i<j enough to avoid reversed duplicates? When can nested loops still be linear? Why does a constant-time pair-count formula not solve an arbitrary pair-sum search?

## Related concepts

[Linearithmic Complexity O(n log n)](08-linearithmic-complexity-o-n-log-n.md) | [Exponential Complexity O(2ⁿ)](10-exponential-complexity-o-2.md)

[Topic index](../README.md) | [Repository root](../../README.md)

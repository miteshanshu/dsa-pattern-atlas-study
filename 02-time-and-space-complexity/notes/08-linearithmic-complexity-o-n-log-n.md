# Linearithmic Complexity O(n log n)

## Central idea

Linearithmic time combines roughly logarithmic levels with roughly linear total work at each level. Merge sort is a concrete example, but divide and conquer does not always produce this growth rate.

## Why this concept exists

When pair-based ordering is too expensive, recursive sorting can reuse the order already established in smaller pieces. The cost depends on how those pieces are combined and on the chosen mutation and memory contract.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Divide and Conquer

Merge sort divides a range into two near-equal halves. Each sorted half becomes a source for a merge. Compare the two front values, take the smaller and advance only that side. When one side runs out, copy the rest of the other.

For a range of length n, merging and copy-back take Theta(n) work. Across one recursion level, disjoint ranges contain n elements in total. There are Theta(log n) non-leaf levels, giving Theta(n log n). The recurrence is T(n)=T(floor(n/2))+T(ceil(n/2))+Theta(n).

### Efficient Sorting

The public mergeSort method clones the input and allocates one shared merge buffer. It preserves the caller's array. A separate iterative heapSortInPlace method provides O(n log n) worst-case time with O(1) auxiliary workspace, but mutates the input and is not stable as a general record sort.

Taking equal front values from the left preserves relative order during a merge. Primitive int outputs cannot expose the identity of equal items, so this stability property comes from the rule, not an int-array identity test.

## Visual explanation

![Diagram: 08 linearithmic complexity o n log n](../diagrams/08-linearithmic-complexity-o-n-log-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["8,3,6,1"] --> B["sort halves: 3,8 and 1,6"]
 B --> C["merge fronts: 1,3,6,8"]
 C --> D["each level processes n items"]
 D --> E["logarithmic levels; n log n<br/>total"]
```

</details>

[Editable source](../diagrams/08-linearithmic-complexity-o-n-log-n.mmd).

## Brute-force and improved approaches

Repeatedly selecting the next smallest item by scanning the remaining unsorted values can take quadratic work. Merge sorting reduces repeated comparison through sorted halves. If minimal extra workspace is part of the contract, use the supplied heap alternative rather than calling a copied merge routine in-place.

## Step-by-step working

For [8,3,6,1], the halves become [3,8] and [1,6]. Compare 3 and 1, take 1, then 3, then 6, and finally the remaining 8. The returned array is [1,3,6,8]; the original remains unchanged.

## Java implementation

```java
  public static int[] mergeSort(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] sorted = values.clone();
    mergeRange(sorted, new int[sorted.length], 0, sorted.length);
    return sorted;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/SearchAndSortPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| left front | right front | next output |
|---|---|---|
| 3 | 1 | 1 |
| 3 | 6 | 3 |
| 8 | 6 | 6 |
| 8 | exhausted | 8 |

## Complexity analysis

This merge implementation takes Theta(n log n) time for n>=2, Theta(n) output storage, Theta(n) merge-buffer workspace and O(log n) active frames. A shared buffer avoids allocating a new full buffer at every recursive node. Empty input still has constant handling.

## Problem-solving patterns

### Divide and Conquer

Divide and Conquer describes the split/solve/combine structure, not a universal runtime. A balanced sum has constant combine work and runs in Theta(n). [Detailed guide](../../patterns/divide-and-conquer-analysis.md).

### Efficient Sorting

Efficient Sorting compares the complete time, memory, stability and mutation contract rather than only the headline bound. [Detailed guide](../../patterns/efficient-sorting.md).

## Edge cases

Empty and singleton arrays return independent sorted copies. Odd range lengths split safely. Duplicate and extreme int values are compared directly without subtraction overflow. Null is rejected.

## Common mistakes

Do not equate recursion depth with total work. Do not omit the output clone or merge buffer from memory accounting. Sorting may also lose original-index meaning for an index-returning task.

## Practice problems

### Easy

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/). Use the [increasing hints and original solution](../../problem-sets/contains-duplicate.md) to connect this note's reasoning to a concrete input/output contract.

### Medium

- [Sort an Array](https://leetcode.com/problems/sort-an-array/). Use the [increasing hints and original solution](../../problem-sets/sort-an-array.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Count total work per level. Include combining and copies. Choose sorting by space, stability and mutation requirements as well as growth.

## Interview questions

Why does merge sorting have linear work per level? Why is divide-sum only linear overall? Which provided sort fits a constant-workspace requirement?

## Related concepts

[Linear Complexity O(n)](07-linear-complexity-o-n.md) | [Quadratic Complexity O(n²)](09-quadratic-complexity-o-n.md)

[Topic index](../README.md) | [Repository root](../../README.md)

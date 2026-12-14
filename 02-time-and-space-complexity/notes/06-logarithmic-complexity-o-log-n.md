# Logarithmic Complexity O(log n)

## Central idea

Logarithmic work appears when each constant-cost step removes a fixed fraction of what remains. I look for a proven reduction, not simply a loop variable that happens to change quickly.

## Why this concept exists

Reducing the candidate set geometrically can make a large lookup practical. The reduction must preserve every still-possible answer; deleting half the data without that argument is just losing information.

## Prerequisites

Use array indices, loops, method contracts and fixed-width arithmetic from [programming fundamentals](../../01-programming-fundamentals/README.md). For recursive examples, trace one call and its returned value before counting the whole call tree.

## Core explanation

### Halving

For positive n, repeatedly replacing n with floor(n/2) reaches zero after floor(log2(n))+1 positive states. The sequence 13,6,3,1 has four states. The base of a logarithm changes a constant factor when the base is fixed and greater than one.

### Binary Search

For an ascending array, keep an inclusive candidate interval [low,high]. If the midpoint value is below the target, every value at or left of it is too small. Otherwise, when the midpoint is too large, every position at or right of it is impossible. Equality can return immediately for an any-match contract.

The midpoint low+(high-low)/2 avoids adding two possibly large indices. Updates exclude the tested midpoint, so the interval strictly shrinks after an unsuccessful comparison. Empty intervals terminate with -1.

A logarithmic number of rounds is not enough by itself. If each round copies or scans the remaining array, add those costs. This implementation updates indices and reads one midpoint without allocating subarrays or validating the entire ordering.

## Visual explanation

![Diagram: 06 logarithmic complexity o log n](../diagrams/06-logarithmic-complexity-o-log-n.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["candidates 0..4"] --> B["middle 2 contains 6"]
 B --> C["target 9; keep 3..4"]
 C --> D["middle 3 matches; return 3"]
```

</details>

[Editable source](../diagrams/06-logarithmic-complexity-o-log-n.mmd).

## Brute-force and improved approaches

A one-off search of an arbitrary unsorted array can use a linear scan. Binary search improves the query once order is trusted. Sorting solely for one query usually adds more asymptotic work than the scan; many repeated queries can make preprocessing worthwhile.

## Step-by-step working

For [1,4,6,9,13] and target 9, the first midpoint is index 2 with value 6. Move low to 3. The next midpoint is 3, which matches. For target 8, high moves to 2 after that second comparison and the interval becomes empty.

## Java implementation

```java
  public static int binarySearch(int[] sorted, int target) {
    Objects.requireNonNull(sorted, "sorted");
    int low = 0, high = sorted.length - 1;
    while (low <= high) {
      int middle = low + (high - low) / 2;
      if (sorted[middle] == target) return middle;
      if (sorted[middle] < target) low = middle + 1;
      else high = middle - 1;
    }
    return -1;
  }
```

Use the [complete compiled class](../src/main/java/atlas/complexity/SearchAndSortPatterns.java), including imports and helpers. Run `mvn -pl 02-time-and-space-complexity -am test` from the repository root. This excerpt is not an independent standalone class.

## Detailed dry run

| low | high | middle and action for 9 |
|---|---|---|
| 0 | 4 | 2 has 6; low=3 |
| 3 | 4 | 3 has 9; return 3 |

## Complexity analysis

Worst-case time grows as Theta(log n) for n>=2, with constant handling for n=0 or 1. A uniform boundary-safe expression is Theta(1+log(n+1)). Best case is Theta(1). Iteration uses O(1) auxiliary storage.

## Problem-solving patterns

### Halving

Halving establishes a logarithmic count only when a constant fraction disappears and step cost is included. [Detailed guide](../../patterns/halving-analysis.md).

### Binary Search

Binary Search uses sorted order to prove that the discarded interval contains no answer. [Detailed guide](../../patterns/binary-search-complexity.md).

## Edge cases

Empty input returns -1. A singleton can match or fail. Duplicate values may return any matching index. Null is rejected. Unsorted input violates a stated precondition rather than being silently sorted.

## Common mistakes

Do not use low=middle or high=middle with this inclusive template. Do not assume it returns the first duplicate. A linked list has different midpoint-access costs.

## Practice problems

### Easy

- [Binary Search](https://leetcode.com/problems/binary-search/). Use the [increasing hints and original solution](../../problem-sets/binary-search.md) to connect this note's reasoning to a concrete input/output contract.

## Revision notes

Prove the discard rule, preserve the candidate interval and ensure progress. Keep preprocessing and per-round work visible.

## Interview questions

Why can the left half be discarded after a too-small midpoint? What changes for the first duplicate? Why does a recursion with two half-size children need more than a depth count?

## Related concepts

[Constant Complexity O(1)](05-constant-complexity-o-1.md) | [Linear Complexity O(n)](07-linear-complexity-o-n.md)

[Topic index](../README.md) | [Repository root](../../README.md)

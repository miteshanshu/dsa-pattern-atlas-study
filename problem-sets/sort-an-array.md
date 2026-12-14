# Sort an Array

Medium | LeetCode 912 | [Official statement](https://leetcode.com/problems/sort-an-array/)

## Contract

Return values in ascending order without relying on a built-in sorting function. The official statement asks for O(n log n) time and the smallest possible extra space, with at most 50000 elements. This solution sorts the supplied int array itself.

## Pattern recognition

A complete ordering is required and values have no narrow enough domain promised to justify a frequency array as the general solution. Iterative heap sort fits the worst-case time and constant-workspace aim.

## Straightforward baseline

Repeatedly scan for the next smallest remaining value and place it. The growing sorted prefix is correct, but repeated scans can take Theta(n²) time. Merge sort improves time but the provided copied implementation allocates a result and buffer.

## Hints in increasing detail

1. Can a structure expose the greatest remaining item without rescanning the whole prefix?

2. Build a max heap in the original array.

3. Move the root to the last unsorted position, shrink the heap boundary and sift the replacement downward.

## Original solution

Build a max heap bottom-up. On each extraction, swap its root with the final unsorted cell. Restore the heap inside the shortened prefix using an iterative sift. The public sortArray adapter returns the same mutated array after sorting.

## Why it is correct

Before every extraction the prefix is a max heap and the suffix is already in final ascending order. The root is a greatest remaining value, so placing it immediately before the suffix is correct. Restoring the prefix heap preserves the invariant.

## Dry run

For [3,1,2], root 3 moves to the final cell, leaving heap [2,1] and suffix [3]. Next 2 moves behind 1, producing [1,2,3]. The helper only reads a child after checking it lies inside the current heap boundary.

## Java implementation

```java
  public static void heapSortInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int root = values.length / 2 - 1; root >= 0; root--) siftDown(values, root, values.length);
    for (int end = values.length - 1; end > 0; end--) {
      int greatest = values[0];
      values[0] = values[end];
      values[end] = greatest;
      siftDown(values, 0, end);
    }
  }
```

The [complete implementation](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java) includes all imports, validation and helpers. This is an excerpt, not a standalone class.

### Judge-style repository adapter

```java
  public static int[] sortArray(int[] nums) {
    SearchAndSortPatterns.heapSortInPlace(nums);
    return nums;
  }
```

[Complete adapters](../02-time-and-space-complexity/src/main/java/atlas/complexity/PracticeAdapters.java) are compiled and tested within this repository. They delegate to the implementation above. An isolated judge submission must also include those algorithm/helper bodies and use the judge's required class name; the adapter alone is not a self-contained submission.

## Complexity and tradeoffs

O(n) heap construction plus O(n log n) worst-case extraction work. Auxiliary workspace is O(1), and the returned array aliases the input. The algorithm is not stable as a general record sort. A caller-side clone would make that complete workflow use O(n) extra storage.

## Boundaries and failure modes

Tests include empty and singleton extensions, odd/even lengths, duplicates, sorted/reversed data and extreme int values. Compare values directly rather than subtracting them. The complete helper source is linked below; the top-level method depends on siftDown.

## Run the checks

`mvn -pl 02-time-and-space-complexity -am test` runs the compiled implementations, judge-style adapters, boundary cases and independent oracles. [JUnit source](../02-time-and-space-complexity/src/test/java/atlas/complexity/ComplexityPatternsTest.java).

## Sources

Problem identity, difficulty and contract were checked against the official statement and question metadata on 22 November 2026. See topic-scoped reference checks.

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

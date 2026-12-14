# Binary Search

Easy | LeetCode 704 | [Official statement](https://leetcode.com/problems/binary-search/)

## Contract

Find the target index in an ascending array, or return -1 when absent. The official statement gives unique values and up to 10000 elements. The library method also permits duplicates and then returns any matching position; it does not promise a first occurrence.

## Pattern recognition

Sorted random access gives a discard rule. A midpoint below the target excludes every earlier index. This fits binary search because order, not the mere presence of an array, makes elimination safe.

## Straightforward baseline

Scan from the beginning and compare each value with the target. This needs O(n) worst-case time and O(1) workspace. It remains a sensible baseline when no order guarantee exists.

## Hints in increasing detail

1. What does the ascending order tell you after one comparison?

2. Keep an inclusive interval containing all still-possible target positions.

3. After an unsuccessful midpoint comparison, use middle+1 or middle-1 so the tested position is excluded.

## Original solution

Maintain low and high. Compute middle=low+(high-low)/2. Return middle on equality. Otherwise remove the half whose values are all too small or too large. If low exceeds high, no candidate remains.

## Why it is correct

Initially every position is a candidate. The sorted-order argument preserves every possible match after each update. Strict interval shrinkage guarantees termination, and an empty interval certifies absence.

## Dry run

For [1,4,6,9,13] and target 9, middle=2 contains 6, so low becomes 3. The next middle=3 contains 9, so return 3. For target 8, high becomes 2 and return -1 after the interval empties.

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

The [complete implementation](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java) includes all imports, validation and helpers. This is an excerpt, not a standalone class.

### Judge-style repository adapter

```java
  public static int search(int[] nums, int target) {
    return SearchAndSortPatterns.binarySearch(nums, target);
  }
```

[Complete adapters](../02-time-and-space-complexity/src/main/java/atlas/complexity/PracticeAdapters.java) are compiled and tested within this repository. They delegate to the implementation above. An isolated judge submission must also include those algorithm/helper bodies and use the judge's required class name; the adapter alone is not a self-contained submission.

## Complexity and tradeoffs

Worst-case Theta(log n) time for growing n and O(1) auxiliary workspace. There is no hidden sortedness-check scan. A wrapper that validates or sorts arbitrary input has additional work. Best case is an immediate midpoint match.

## Boundaries and failure modes

The exercise has nonempty distinct input, but tests also cover empty arrays, duplicates and extreme int values. Null is rejected. Never index the input using an unchecked -1 result.

## Run the checks

`mvn -pl 02-time-and-space-complexity -am test` runs the compiled implementations, judge-style adapters, boundary cases and independent oracles. [JUnit source](../02-time-and-space-complexity/src/test/java/atlas/complexity/ComplexityPatternsTest.java).

## Sources

Problem identity, difficulty and contract were checked against the official statement and question metadata on 22 November 2026. See topic-scoped reference checks.

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

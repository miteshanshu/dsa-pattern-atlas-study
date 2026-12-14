# Contains Duplicate

Easy | LeetCode 217 | [Official statement](https://leetcode.com/problems/contains-duplicate/)

## Contract

Return whether any value appears at least twice. The official statement allows up to 100000 elements and values between -1000000000 and 1000000000. Original order need not be returned, but the supplied methods deliberately preserve the input.

## Pattern recognition

The question asks whether a previously observed value appears again. A set is a sufficient processed-prefix summary. There is no need to retain occurrence positions or list every duplicate pair.

## Straightforward baseline

Compare every unordered index pair. That is Theta(n²) time in the all-distinct case and O(1) workspace. Keep it as a small-input oracle. Sorting is another alternative: equal values become adjacent.

## Hints in increasing detail

1. What information about the processed prefix is enough?

2. A set can tell whether the current value has already appeared.

3. HashSet.add returns false when the value was already present, so that operation can both test and update the summary.

## Original solution

Create an empty set. For each input value, try to add it. A failed insertion proves a repeat and returns true. If every insertion succeeds, return false. The separate containsDuplicateSorted method clones and heap-sorts before comparing neighbours.

## Why it is correct

Before processing the next value, the set contains exactly the distinct values in the processed prefix. A failed add means a matching earlier position exists. If all adds succeed, no pair of positions has equal values.

## Dry run

On [7,2,9,7], the set states are {7}, {7,2}, {7,2,9}. Adding the final 7 fails and returns true. On [7,2,9], the loop ends and returns false.

## Java implementation

```java
  public static boolean containsDuplicate(int[] values) {
    Objects.requireNonNull(values, "values");
    Set<Integer> seen = new HashSet<>();
    for (int value : values) if (!seen.add(value)) return true;
    return false;
  }
```

The [complete implementation](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java) includes all imports, validation and helpers. This is an excerpt, not a standalone class.

### Judge-style repository adapter

```java
  public static boolean containsDuplicate(int[] nums) {
    return SearchAndSortPatterns.containsDuplicate(nums);
  }
```

[Complete adapters](../02-time-and-space-complexity/src/main/java/atlas/complexity/PracticeAdapters.java) are compiled and tested within this repository. They delegate to the implementation above. An isolated judge submission must also include those algorithm/helper bodies and use the judge's required class name; the adapter alone is not a self-contained submission.

## Complexity and tradeoffs

Expected O(n) time under the standard dispersion model for hash-table operations, and O(n) auxiliary storage in the all-distinct case. This is not an unconditional worst-case linear guarantee. The preserved-input heap alternative gives O(n log n) worst-case time with an O(n) clone and O(1) sorting workspace.

## Boundaries and failure modes

Empty and singleton arrays return false as a library extension. Negative values and duplicate extreme ints are covered. Neither method sorts the caller array. Null is rejected. Expected hashing cost is not an average over an unstated distribution of input positions.

## Run the checks

`mvn -pl 02-time-and-space-complexity -am test` runs the compiled implementations, judge-style adapters, boundary cases and independent oracles. [JUnit source](../02-time-and-space-complexity/src/test/java/atlas/complexity/ComplexityPatternsTest.java).

## Sources

Problem identity, difficulty and contract were checked against the official statement and question metadata on 22 November 2026. See topic-scoped reference checks.

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

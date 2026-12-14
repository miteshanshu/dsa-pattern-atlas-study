# Subsets

Medium | LeetCode 78 | [Official statement](https://leetcode.com/problems/subsets/)

## Contract

Return all value-subsets of a distinct-value array, with no duplicate subsets and no required result order. The official range is one to ten input values. The library also defines the mathematically useful empty-input result as one empty subset.

## Pattern recognition

Each item has an independent include-or-skip choice, so a binary decision tree describes all subsets. The input is small because the answer count is exponential, not because backtracking makes it inexpensive.

## Straightforward baseline

Enumerate integer masks from 0 through 2^n-1 and inspect each bit to build a subset. This is a useful independent oracle and has the same explicit-output size class as the recursive solution.

## Hints in increasing detail

1. What two decisions exist for one item?

2. Pass the next index and a mutable current subset through recursion.

3. Snapshot the path at index n, and remove the last included value before returning to its parent.

## Original solution

Explore exclusion first. Then append the current value, recurse on inclusion and undo that append. At a completed decision vector, copy the path into the output. The public subsets method validates distinctness and starts with an empty path.

## Why it is correct

Every subset has one unique decision vector. Exclusion and inclusion are disjoint and exhaustive at every index. Restoring the path prevents one branch from changing another, and copying leaves prevents output aliasing.

## Dry run

For [2,5], the output order from this implementation is [], [5], [2], [2,5]. After the skip-2 branch finishes, the path is empty again before 2 is appended for the other branch.

## Java implementation

```java
  private static void chooseSubset(
      int[] values, int index, List<Integer> path, List<List<Integer>> result) {
    if (index == values.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    chooseSubset(values, index + 1, path, result);
    path.add(values[index]);
    chooseSubset(values, index + 1, path, result);
    path.remove(path.size() - 1);
  }
```

The [complete implementation](../02-time-and-space-complexity/src/main/java/atlas/complexity/EnumerationPatterns.java) includes all imports, validation and helpers. This is an excerpt, not a standalone class.

### Judge-style repository adapter

```java
  public static List<List<Integer>> subsets(int[] nums) {
    return EnumerationPatterns.subsets(nums);
  }
```

[Complete adapters](../02-time-and-space-complexity/src/main/java/atlas/complexity/PracticeAdapters.java) are compiled and tested within this repository. They delegate to the implementation above. An isolated judge submission must also include those algorithm/helper bodies and use the judge's required class name; the adapter alone is not a self-contained submission.

## Complexity and tradeoffs

There are 2^n answers. For n>=1 their total stored entries are n*2^(n-1), giving Theta(n*2^n) materialised time and output space. Active recursion, the path and validation set use O(n) auxiliary space excluding output.

## Boundaries and failure modes

Distinct negative values work. Duplicate values are rejected rather than silently deduplicated. Saving the same live ArrayList repeatedly is incorrect. Returning a set of answer lists after a faulty generator does not remove its duplicate generation cost.

## Run the checks

`mvn -pl 02-time-and-space-complexity -am test` runs the compiled implementations, judge-style adapters, boundary cases and independent oracles. [JUnit source](../02-time-and-space-complexity/src/test/java/atlas/complexity/ComplexityPatternsTest.java).

## Sources

Problem identity, difficulty and contract were checked against the official statement and question metadata on 22 November 2026. See topic-scoped reference checks.

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

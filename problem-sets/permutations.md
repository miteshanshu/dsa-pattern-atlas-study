# Permutations

Medium | LeetCode 46 | [Official statement](https://leetcode.com/problems/permutations/)

## Contract

Return every ordering of distinct input values, in any output order. The official statement has at most six input values. Each answer must use all values once; it is not a subset or a selection of arbitrary length.

## Pattern recognition

The next position can choose any unused input value. A used flag per index separates this ordering search from include-or-skip subset decisions.

## Straightforward baseline

Enumerating all length-n index strings and rejecting repeats considers n^n candidates. Building only valid prefixes avoids invalid reuse before a complete candidate is formed. It does not remove the factorial number of required valid answers.

## Hints in increasing detail

1. What makes one next-position choice legal?

2. Track which input indices are already in the current path.

3. Mark, append, recurse, remove and unmark. Snapshot the path when its length reaches n.

## Original solution

Loop over all input indices at a state. Skip used indices. Make one choice, recursively complete the ordering and restore both the path and flag before trying another choice. The public method checks distinct values and provides the initial arrays and lists.

## Why it is correct

Every valid ordering has one unique next-choice sequence. The used flags prohibit repetition within that sequence. Trying every unused value makes the search complete, and fully restoring state makes siblings independent.

## Dry run

For [1,2,3], the prefix [1,2] emits [1,2,3]. Undo 3 and then 2; prefix [1,3] emits [1,3,2]. After undoing 1, the next first value 2 begins a fresh family.

## Java implementation

```java
  private static void choosePermutation(
      int[] values, boolean[] used, List<Integer> path, List<List<Integer>> result) {
    if (path.size() == values.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    for (int i = 0; i < values.length; i++) {
      if (used[i]) continue;
      used[i] = true;
      path.add(values[i]);
      choosePermutation(values, used, path, result);
      path.remove(path.size() - 1);
      used[i] = false;
    }
  }
```

The [complete implementation](../02-time-and-space-complexity/src/main/java/atlas/complexity/EnumerationPatterns.java) includes all imports, validation and helpers. This is an excerpt, not a standalone class.

### Judge-style repository adapter

```java
  public static List<List<Integer>> permute(int[] nums) {
    return EnumerationPatterns.permutations(nums);
  }
```

[Complete adapters](../02-time-and-space-complexity/src/main/java/atlas/complexity/PracticeAdapters.java) are compiled and tested within this repository. They delegate to the implementation above. An isolated judge submission must also include those algorithm/helper bodies and use the judge's required class name; the adapter alone is not a self-contained submission.

## Complexity and tradeoffs

There are n! rows of length n, so explicit output requires Theta(n*n!) time and storage. The template scans n flags at each internal state and stays within that time bound. Working path, flags and recursion use O(n) space excluding output.

## Boundaries and failure modes

The library returns [[]] for empty input, one answer for a singleton and rejects duplicate values. Input is unchanged. Large n is limited by factorial output volume well before an array-index arithmetic bound becomes useful.

## Run the checks

`mvn -pl 02-time-and-space-complexity -am test` runs the compiled implementations, judge-style adapters, boundary cases and independent oracles. [JUnit source](../02-time-and-space-complexity/src/test/java/atlas/complexity/ComplexityPatternsTest.java).

## Sources

Problem identity, difficulty and contract were checked against the official statement and question metadata on 22 November 2026. See topic-scoped reference checks.

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

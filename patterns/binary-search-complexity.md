# Binary search discards impossible positions

## Central idea

Maintain an interval containing every still-possible answer. A sorted order lets one midpoint comparison discard an entire side rather than one position.

## Why it works

If sorted[middle]<target, every value at or left of middle is too small. The next interval starts at middle+1. The symmetric argument moves high to middle-1 when the midpoint is too large.

## Recognition clues

A sorted random-access array supports membership queries, or a monotone decision predicate can be established separately. A small search space alone does not supply monotonicity.

## Preconditions

This template requires ascending values and returns any matching duplicate index. It does not verify sortedness, and it does not promise the first or last duplicate.

## Typical problem types

Sorted membership, ordered lookup and a basis for later boundary-search variants. Binary search on answer needs an additional monotone feasibility proof.

## Template implementation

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

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [1,4,6,9,13] and target 9, low=0,high=4 gives middle=2,value=6. The remaining interval is [3,4], and middle=3 finds 9.

## Step-by-step dry run

The inclusive interval first has five candidates, then two, then the method returns index 3. For target 8, the same first step leaves [3,4], then high becomes 2 and the interval is empty.

## Pattern-specific diagram

![Diagram: binary search complexity](diagrams/binary-search-complexity.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["indices 0..4; middle 2 has 6"] --> B["target 9 is larger"]
 B --> C["indices 3..4; middle 3 has 9"]
 C --> D["return 3"]
 C --> E["target 8 instead: high becomes 2"]
 E --> F["empty interval; return -1"]
```

</details>

[Editable source](diagrams/binary-search-complexity.mmd).

## Complexity

Worst-case Theta(log(n+1)) comparisons for nontrivial growing n, with constant setup for n=0. Best case is Theta(1). Iteration uses O(1) auxiliary storage. Sorting an unsorted input first adds its own cost and may change original indices.

## Common variants

Lower-bound and upper-bound searches keep searching after equality. They require different invariants and return contracts, not a cosmetic change to this method.

## Common mistakes

Failing to exclude middle on an unsuccessful comparison, overflowing low+high, searching unsorted input or checking the returned -1 as an array index.

## Failure conditions

No sorted order or monotone predicate means the discarded side may still hold an answer. On linked lists, reaching a midpoint can itself require a traversal.

## Alternative patterns

Use a linear scan for unsorted one-off membership. Build an index for repeated queries when preprocessing and extra memory are worthwhile.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/binary-search.md).

## Related patterns

[Related reasoning guide](halving-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

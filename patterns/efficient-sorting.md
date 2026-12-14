# Choose a sort by its contract

## Central idea

O(n log n) is not the whole sorting contract. I also check whether input may change, whether equal records must keep their order, and how much workspace is allowed.

## Why it works

A max heap places a greatest remaining item at the root. Swapping it with the last unsorted position fixes that item permanently. Restoring the shortened heap repeats the argument until every position is fixed.

## Recognition clues

Pair enumeration or repeated minimum selection is too expensive, but the output still needs a complete ordering. The choice depends on memory and stability requirements.

## Preconditions

This primitive-int heap sort mutates the array and is not stable as a general record-sorting strategy. The iterative sift-down helper avoids a recursive stack.

## Typical problem types

Deterministic worst-case sorting with constant auxiliary workspace, and comparing that choice with a stable merge routine using an extra buffer.

## Template implementation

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

This excerpt is checked against the [complete compiled class](../02-time-and-space-complexity/src/main/java/atlas/complexity/SearchAndSortPatterns.java). Keep its imports, owning class and helper methods. Run the topic tests with `mvn -pl 02-time-and-space-complexity -am test`. The excerpt is not a standalone class.

## Worked example

For [3,1,2], the max heap already has root 3. Move 3 to the last cell, restore the heap over [2,1], then move 2 into its final position to obtain [1,2,3].

## Step-by-step dry run

The unsorted prefix lengths are 3,2,1. The sorted suffix grows as [3], then [2,3]. Sift-down always chooses the larger existing child before deciding whether the parent must move.

## Pattern-specific diagram

![Diagram: efficient sorting](diagrams/efficient-sorting.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["heap prefix 3,1,2; suffix empty"] --> B["place 3 last; prefix 2,1"]
 B --> C["place 2; prefix 1"]
 C --> D["sorted 1,2,3"]
```

</details>

[Editable source](diagrams/efficient-sorting.mmd).

## Complexity

Bottom-up heap construction is O(n), and n-1 extractions each cost O(log n) at most, giving O(n log n) worst-case time. Auxiliary space is O(1). Equal values can make individual sifts stop early, so do not claim every input needs Theta(n log n) in this exact code.

## Common variants

The provided mergeSort returns a separate array and uses O(n) buffer space with O(log n) stack. Its left-on-tie merge preserves relative order conceptually, though int-only outputs cannot expose identity stability.

## Common mistakes

Describing a copied merge sort as constant-space, subtracting comparator operands and overflowing, or treating a complexity class as proof that mutation and stability requirements match.

## Failure conditions

Heap sort is unsuitable when stable record order is mandatory. Neither general comparison sort uses bounded integer domains the way counting or radix techniques can.

## Alternative patterns

Use merge sorting for stable combining with workspace. Use selection rather than full sorting when only a rank or a few extreme elements are required.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/sort-an-array.md).

## Related patterns

[Related reasoning guide](divide-and-conquer-analysis.md).

[Complexity topic](../02-time-and-space-complexity/README.md) | [Repository root](../README.md)

# Find Pivot Index

[Official problem 724](https://leetcode.com/problems/find-pivot-index/), Easy. Return the leftmost index whose strictly-left sum equals its strictly-right sum. The candidate itself belongs to neither side. An empty side sums to zero. Return minus one if no pivot exists.

The official length is one through ten thousand, and values are between minus one thousand and one thousand. All three examples are `[1,7,3,6,5,6]` returning three, `[1,2,3]` returning minus one, and `[2,1,-1]` returning zero. The negative value in the third example matters: sortedness and monotonic balance are not part of the input promise.

## Required concepts and recognition

This is a position-preserving comparison of overlapping sums. Directly recomputing each side is a useful baseline. Adjacent candidates share nearly all their input, suggesting retained state. A whole-array total and the current strict-left sum determine the strict-right sum without storing a full prefix array.

I separate two decisions. The total provides information about the unprocessed side; forward candidate order settles the requested leftmost result. This is not a claim that an arbitrary one-pass prefix accumulator already knows the future. See [Linear Scan](../patterns/linear-traversal.md) and [Array Traversal](../04-arrays/notes/01-array-traversal.md).

## Hints in increasing detail

1. Write the two strict ranges for a single candidate. Is that candidate included in either sum?
2. Which additions are repeated when moving from candidate i to i+1?
3. Prepare the whole total once, then derive right as total minus left minus the current value.
4. Compare before extending left, and visit candidates in increasing order so the first match is the leftmost.

## Approach 1, sum each candidate's sides

For each position, start two sums at zero. Add components before it to left and components after it to right. Return immediately on equality. This is a direct implementation of the definition, using long for the generalized course domain.

```java
  public static int pivotByRescan(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int candidate = 0; candidate < values.length; candidate++) {
      long left = 0, right = 0;
      for (int i = 0; i < candidate; i++) left += values[i];
      for (int i = candidate + 1; i < values.length; i++) right += values[i];
      if (left == right) return candidate;
    }
    return -1;
  }
```

The strict inequalities around candidate are deliberate. Changing either range to include candidate would compare a different quantity. Because candidates are checked from zero upward, a returned match is the leftmost pivot, not merely some pivot.

## Approach 2, reuse a prepared total

The unchanged array decomposes into strict-left range, current value and strict-right range. Prepare total in one pass. In the candidate pass, left begins as the empty-prefix sum. Derive right, compare, and extend left only when moving to the next candidate.

```java
  public static int pivotWithTotal(int[] values) {
    Objects.requireNonNull(values, "values");
    long total = 0;
    for (int value : values) total += value;
    long left = 0;
    for (int i = 0; i < values.length; i++) {
      long right = total - left - values[i];
      if (left == right) return i;
      left += values[i];
    }
    return -1;
  }
```

The [complete compiled class](../04-arrays/src/main/java/atlas/arrays/ArrayTraversalPatterns.java) supplies Objects and the method owners. Run `mvn -pl 04-arrays -am test` from the repository root. Both methods reject null, accept empty arrays with result minus one and support arbitrary int values as a course generalization. Neither writes the input. Every segment sum fits long under the conservative int-array length/value bound proved in the source note. Official sums fit int, but the broader helper does not assume that narrower bound.

## Correctness

The direct method computes both sides from their definitions, so equality means exactly that the candidate is a pivot. Returning the first equality in forward order gives the leftmost answer. If every candidate fails, no pivot exists.

For the reused-state method, before candidate i, left is the sum of original positions strictly below i. The invariant holds initially because the strict-left range at zero is empty. Total remains the unchanged whole-array sum. Subtracting left and the current value therefore gives exactly the strict-right sum. A matching comparison proves the pivot condition. If it fails, adding the current value extends left to exactly the range needed by i+1. Earlier failures prove any returned candidate is leftmost. Each failed iteration advances the index, so the scan terminates.

## Detailed dry run

![Diagram: find pivot index](diagrams/find-pivot-index.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 1, 7, 3, 6, 5, 6<br/>Prepare total 28; left starts 0"] --> B["Candidate 0<br/>left 0, current 1, right 27<br/>Fail; extend left to 1"]
 B --> C["Candidate 1<br/>left 1, current 7, right 20<br/>Fail; extend left to 8"]
 C --> D["Candidate 2<br/>left 8, current 3, right 17<br/>Fail; extend left to 11"]
 D --> E["Candidate 3<br/>left 11, current 6, right 11<br/>First equality; return 3"]
```

</details>

[Editable source](diagrams/find-pivot-index.mmd). The sum eleven on the left is one plus seven plus three. The sum eleven on the right is five plus six. The current six at index three is excluded from both.

For `[2,1,-1]`, total is two. At candidate zero, left is zero and right is two minus zero minus two, also zero. Return zero before adding the candidate. For `[1,2,3]`, the strict-side pairs are zero/five, one/three and three/zero, so every candidate fails.

## Complexity and selection

For nonempty growing input, the direct method has Theta(n) best-case work because candidate zero still sums the other n-1 components. Its worst case is Theta(n^2): an even-length array of equal positive values has no pivot, so n candidates each require n-1 additions. It uses O(1) auxiliary state.

The prepared-total method is Theta(n) for nonempty input with O(1) auxiliary state. It performs one full total pass and a possibly early-ending candidate pass. A pivot at zero does not remove the first pass. Both empty cases have constant work. No result array or prefix table is allocated by these methods.

Sorting is not a valid shortcut because the answer refers to original positions and their strict sides. Binary search needs a monotonic condition that signed input does not supply. Even the word balance does not create such an ordering guarantee.

## Edge cases and common mistakes

Any singleton has pivot zero, regardless of its value. All-zero arrays have several pivots, so the first-return rule must produce zero. A pivot may be at either edge. Negative values can cancel. Large generalized components can make int sums wrap and create false comparisons.

Do not include the candidate on a side, update left before the comparison, return the value instead of its index, or stop at the first matching candidate found in reverse order. On `[0,0]`, that reverse stopping rule returns one instead of zero. Changing direction requires changing and proving the selection rule too.

## Verification and judge mapping

Tests cover all official examples, emptiness, singleton and full-int course extensions, both edges, multiple pivots, no pivot, signed extrema, cancellation and unchanged input. Six thousand seeded arrays compare both methods with an independent BigInteger prefix-array oracle. The optimized method is separately checked at the official maximum length and magnitude. That large boundary check is not claimed for every quadratic baseline input.

The actual Java judge method is `public int pivotIndex(int[] nums)` inside Solution. For a self-contained judge adaptation, use either method body under that name and retain the Objects import. The packaged course class is not an unchanged judge submission. The direct and reused methods have the same read-only result contract.

[Array Traversal](../04-arrays/notes/01-array-traversal.md) | [Direction comparison](../comparisons/forward-vs-reverse-traversal.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)

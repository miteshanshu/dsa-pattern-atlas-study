# Reverse a non-increasing suffix

Reversal is enough because the suffix is already ordered. I am not reversing an arbitrary suffix and hoping it becomes sorted. The proof depends on how the pivot and its rightmost strict successor were chosen.

## Preconditions, recognition and template

After [rightmost pivot finding](rightmost-pivot-finding.md), the suffix after p is non-increasing. Its head is larger than the pivot. Scan from the right until finding a value strictly greater than the pivot, swap the two, then reverse only `[p+1,n)`. The complete compiled template is in [LexicographicPermutations](../04-arrays/src/main/java/atlas/arrays/LexicographicPermutations.java), embedded in the [source note](../04-arrays/notes/19-next-permutation.md#complete-compiled-java).

## Template implementation

```java
public static boolean nextInPlace(int[] values) {
    Objects.requireNonNull(values, "values");
    int pivot = values.length - 2;
    while (pivot >= 0 && values[pivot] >= values[pivot + 1]) pivot--;
    boolean advanced = pivot >= 0;
    if (advanced) {
      int successor = values.length - 1;
      // The suffix is non-increasing, so the rightmost strict greater is smallest.
      while (values[successor] <= values[pivot]) successor--;
      swap(values, pivot, successor);
    }
    // Also handles no pivot: the entire non-increasing array wraps to minimum.
    reverse(values, pivot + 1, values.length - 1);
    return advanced;
  }
```

This exact method belongs inside the linked LexicographicPermutations class. It uses java.util.Objects and the private swap/reverse helpers embedded in the main note. The pivot and suffix steps are shown together so their preconditions remain visible.

![Diagram: reverse nonincreasing suffix](diagrams/reverse-nonincreasing-suffix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 1 3 2 2"] --> B["Pivot value 1 at index 0"]
 B --> C["Choose rightmost 2, index 3"]
 C --> D["Swap: 2 3 2 1"]
 D --> E["Suffix 3 2 1 remains non-increasing"]
 E --> F["Reverse suffix: 2 1 2 3"]
 F --> G["Counterexample: choose index 2 instead"]
 G --> H["Swap gives 2 3 1 2, not an ordered suffix"]
 H --> I["Reversing gives 2 2 1 3: skips the answer"]
```

</details>

## Why the post-swap suffix stays ordered

Call the old pivot x and its selected successor y. Every suffix item before y is at least y and therefore greater than x. Every item after y is at most x, otherwise scanning from the right would have stopped later. Replacing y with x keeps the suffix non-increasing. Reversal therefore makes it non-decreasing, the minimum ordering of exactly those remaining values.

For `[1,3,2,2]`, the pivot is 1. The rightmost 2 at index 3 is the successor. Swapping gives `[2,3,2,1]`; reversing indices 1..3 gives `[2,1,2,3]`. Choosing the other 2 gives `[2,3,1,2]`. Its suffix is not non-increasing. Reversal gives `[2,2,1,3]`, which skips the true next array. Equal successor values do not make their positions interchangeable for this proof.

The reversal loop exchanges the outermost unplaced suffix items, then moves both endpoints inward. Its invariant is that the already placed ends equal the reverse of the original suffix ends. Each swap fixes two positions. The loop terminates when the remaining middle has at most one item. It costs O(n-p-1) time, O(1) auxiliary storage, and never changes positions before p+1.

## Alternatives and failures

Sorting the post-swap suffix works even if a full scan selected another copy of the least greater value. It is a valid intermediate strategy, but a general sort loses the linear/constant-workspace simplicity. The Java library's sort workspace is not claimed constant here. Reversal cannot replace arbitrary sorting without the proven non-increasing precondition.

With no pivot, the whole input is non-increasing. Reverse all of it for wrap. With a final-pair ascent, the suffix has one item and reversal does no swaps. All-equal input still scans linearly before its harmless wrap. The previous-permutation variant uses the opposite order. Clone only when the caller needs an unchanged original, and count that storage.

## Practice and revision

Use [31](../problem-sets/next-permutation.md) to distinguish wrap from absence and [556](../problem-sets/next-greater-element-iii.md) to reject wrap. Trace the duplicate-copy counterexample before writing code. Ask what invariant justifies reversal; "because it is faster than sort" is not a correctness argument.

[Source note](../04-arrays/notes/19-next-permutation.md) | [Pivot Finding](rightmost-pivot-finding.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)

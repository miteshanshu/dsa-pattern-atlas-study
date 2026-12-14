# Rightmost pivot finding

I use a pivot when the goal is the smallest lexicographic increase. Here "pivot" means the first position that changes, not a quicksort partition value. It is not automatically the largest value or the first ascent from the left.

## Recognition, preconditions and template

The input is a finite sequence under an ordinary total value order. The result rearranges the same multiset and must be the immediate next lexicographic arrangement. A scan from right finds a maximal non-increasing suffix. If it consumes the array, no strict successor exists. Otherwise its left neighbor is the pivot. Duplicates extend the suffix, so equality belongs in the scan condition.

The compiled template is the `pivot` loop in [LexicographicPermutations](../04-arrays/src/main/java/atlas/arrays/LexicographicPermutations.java). The [source note](../04-arrays/notes/19-next-permutation.md#complete-compiled-java) embeds the complete class, including its private swap/reverse helpers.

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

![Diagram: rightmost pivot finding](diagrams/rightmost-pivot-finding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read from right: 1 3 3 2"] --> B["3 >= 2: extend maximal suffix"]
 B --> C["3 >= 3: equality also extends suffix"]
 C --> D["1 < 3: stop at pivot 0"]
 D --> E["No suffix-only change can increase input"]
 E --> F["Change this latest possible position"]
```

</details>

## Why the position is forced

Take `[1,3,3,2]`. The suffix `[3,3,2]` is maximal for those values. Any suffix-only rearrangement is no larger. Index 0 is followed by a larger value and can increase. In a longer prefix, changing an earlier position would make a larger jump. Lexicographic comparison settles at the earliest changed position, so preserving the longest possible prefix is the first priority.

The loop invariant is that the already examined suffix is non-increasing. A failed strict-ascent test extends it left. When the loop stops, either no position remains or the pivot has a larger suffix neighbor. The index decreases each iteration, so termination is finite. The loop costs O(n) worst-case comparisons and O(1) storage. A final ascending pair stops immediately.

## What happens after the pivot

Finding a changeable position is not the whole algorithm. Choose the least larger suffix value and make the suffix minimum, as [Reverse Suffix](reverse-nonincreasing-suffix.md) proves. Swapping with any greater value gives some greater array, not necessarily the next one.

The previous-permutation variant reverses the value inequalities and starts from a non-decreasing suffix. A ranking/unranking task may need counting rather than repeated pivot steps. A next-greater-item task asks about positions independently and often uses a monotonic stack; do not transfer this proof to it.

## Practice, failure cases and revision

[31](../problem-sets/next-permutation.md) combines pivot selection with in-place wrap. [556](../problem-sets/next-greater-element-iii.md) adds decimal overflow and forbids wrap. The pivot condition is unchanged, but the missing-pivot action differs.

Do not use a strict-decrease suffix condition; it stops too early at equal values. Do not select the first ascent from the left. Do not sort before searching. Null is rejected by the helper; empty and singleton extensions have no pivot. Signed-int comparisons are safe because no subtraction is used.

For revision, explain why no change strictly to the right can increase the array. Then identify exactly where the first possible increase occurs. This proof depends on lexicographic order and multiset-preserving rearrangement.

[Source note](../04-arrays/notes/19-next-permutation.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)

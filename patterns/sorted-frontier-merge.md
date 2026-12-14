# Merge Two Sorted Frontiers

![Diagram: sorted-frontier-merge](../07-sorting-algorithms/diagrams/sorted-frontier-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Sorted unread left: 1,4"]
    N1["Sorted unread right: 2,3"]
    N2["Take 1 then 2 then 3"]
    N3["Drain 4 after right is exhausted"]
    N4["Left-first ties keep original identity order"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

Two pointers are useful here because each unread source is ordered. The next answer can only be one of the two current heads. I do not search inside either run after each choice. If that precondition is missing, comparing the heads is not enough.

[Merge Sort](../07-sorting-algorithms/notes/04-merge-sort.md) · [Balanced decomposition](balanced-range-decomposition.md) · [Actual merge ledger](../worked-examples/merge-range-ledger.md)

## State the frontier invariant

Let left point into [lo,mid), right into [mid,hi), and out into the destination. Before each write, both unread suffixes remain sorted. The destination prefix is the sorted union of everything consumed so far. Every original occurrence is either in that written prefix or in exactly one unread suffix.

Choose the smaller available head, write it and advance its pointer. No later value in the same sorted suffix can precede that head, and the other source's head is its smallest candidate too. This proves the greedy choice. Each write consumes one occurrence. The merge therefore finishes in linear work and preserves the multiset.

## Exhaustion is not a special ordering value

If left reaches mid, drain right. If right reaches hi, drain left. Do not invent an int sentinel larger than every legal value, because Integer.MAX_VALUE is ordinary input here. Bounds checks are part of the complete function, not omitted interview shorthand.

The destination must not overwrite unread input. The array library copies the range into a shared buffer, then reads only from that buffer during the merge. Easy 88 can write backward into unused slots under a different capacity contract. A linked merge detaches and rewires nodes. These are separate aliasing arguments.

## Stability is a source-order promise

Use left <= right for primitive keys, or choose right only when it strictly precedes left under a comparator. On equal keys, left wins. Contiguous left-side records originally preceded contiguous right-side records, so their relative order survives the combine.

For [2A] and [2B], a right-first tie yields [2B,2A]. Numeric output remains [2,2], hiding the error. Tagged-reference tests check identity, not only values. A noncontiguous alternating split can itself reorder equal keys, even if every local merge chooses left on equality. Stability requires the whole pipeline.

## What two pointers save

Every source pointer advances at most its run length. There are at most a+b-1 head comparisons for two nonempty runs of lengths a and b, followed by draining. There are exactly a+b destination writes. Copying a range to scratch adds a+b buffer writes in this implementation. It does not add key comparisons.

Pointers are constant state, but that does not make the whole array algorithm constant-space. The scratch buffer has linear capacity. A full retained merge trace has still more storage. Read-only stream merging can keep two current heads, but emitted output and stream failures require their own lifetime contract.

## Ordered boundaries and reversed magnitude fronts

After both child ranges are sorted, max(left) <= min(right) proves their concatenation is already sorted. An adaptive variant may skip copying and merging. Checking before sorting the children is unsafe: [1,9,2,10] has apparently ordered outer endpoints but an unordered interior.

For sorted squares, the most negative and most positive remaining values compete for the largest square. Fill the answer backward and advance the chosen end. This is a frontier merge without recursive decomposition. Its multiplication fits int only because the native values are bounded by 10000 in magnitude. That bound is not transferred to the general full-int merge-sort library.

For revision, give the sorted-source precondition, occurrence invariant, aliasing rule and tie policy before writing the loop. Then count advances, comparisons, writes and auxiliary storage separately.


## Template implementation

The [compiled template class](../07-sorting-algorithms/src/main/java/atlas/sorting/RangeMergeTemplates.java) keeps the two mapped operations separate. Its complete source is below. `divideAndConquer` returns a detached array and allocates child slices recursively. It has O(n log n) total allocation volume but O(n) peak auxiliary live arrays plus O(log n) frames, unlike the reusable-buffer library. `mergeSorted` trusts its sorted-input precondition and returns a new array. It does not validate ordering or mutate either source. Length addition is checked before allocating the result.

```java
package atlas.sorting;

import java.util.Objects;

/** Minimal standalone templates for the two mapped pattern guides. */
public final class RangeMergeTemplates {
    private RangeMergeTemplates() { }
    public static int[] divideAndConquer(int[] input) {
        Objects.requireNonNull(input);
        if (input.length < 2) return input.clone();
        int mid = input.length / 2;
        int[] left = divideAndConquer(java.util.Arrays.copyOfRange(input, 0, mid));
        int[] right = divideAndConquer(java.util.Arrays.copyOfRange(input, mid, input.length));
        return mergeSorted(left, right);
    }
    /** Both arrays must already be sorted in nondecreasing order. */
    public static int[] mergeSorted(int[] left, int[] right) {
        Objects.requireNonNull(left); Objects.requireNonNull(right);
        int[] result = new int[Math.addExact(left.length, right.length)];
        int i = 0, j = 0;
        for (int out = 0; out < result.length; out++) {
            if (i == left.length) result[out] = right[j++];
            else if (j == right.length) result[out] = left[i++];
            else if (left[i] <= right[j]) result[out] = left[i++];
            else result[out] = right[j++];
        }
        return result;
    }
}
```

The tests execute these exact compiled methods on the same exhaustive and seeded inputs as the library, with each template merge receiving independently sorted halves. The main library remains the version used for exact work counters and trace evidence.


## Trace the template and choose a task

Merge left [1,4] and right [2,3]. Pointers start at zero. Write 1 and advance left; write 2 and advance right; write 3 and advance right again; right is exhausted, so drain 4. The result uses four writes and three head comparisons. Both source arrays are unchanged. With [2A] and [2B], choosing left on a tie is the conceptual stable rule, although the int template itself stores no identity tags.

[Easy 977](../solutions/sorted-squares-two-frontiers-977.md) consumes opposite magnitude fronts into a backward output. [Medium 148](../solutions/sort-list-bottom-up-148.md) rewires sorted linked runs instead of allocating an output array. [Hard 493](../solutions/reverse-pairs-cross-half-493.md) counts with one monotone cross pointer, then restarts pointers for merging. See [practice hints](../problem-sets/merge-sort-practice.md). A heap is an alternative for many sorted sources; repeated scanning of every source head changes the cost. The later merge-k row remains unfinished.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)

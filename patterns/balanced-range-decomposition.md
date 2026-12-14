# Balanced Range Decomposition

![Diagram: balanced-range-decomposition](../07-sorting-algorithms/diagrams/balanced-range-decomposition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Range [lo,hi), length below 2 stops"]
    N1["Split at lo plus half the length"]
    N2["Solve both strictly smaller children"]
    N3["Each returns sorted original occurrences"]
    N4["Linear combine proves parent contract"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

Divide and conquer has three obligations: make smaller valid problems, solve them, and combine their answers. I write the combine contract before trusting the recursion. For merge sort, each child must return a sorted permutation of its own contiguous range. The parent needs both facts, not sortedness alone.

[Merge Sort](../07-sorting-algorithms/notes/04-merge-sort.md) · [Two-frontier merge](sorted-frontier-merge.md) · [Sorting chapter](../07-sorting-algorithms/README.md)

## Why the midpoint is part of the algorithm

A half-open interval [lo,hi) splits at lo+(hi-lo)/2. Its children [lo,mid) and [mid,hi) cover exactly the original occurrences. With length at least two, both children are shorter. This gives termination and logarithmic depth. The expression avoids adding two potentially large indices.

A split of one value versus all remaining values would terminate too. However, linear combine work at every step would sum to a quadratic cost. Balanced sizes, not recursion syntax, give the efficient recurrence.

## Make the induction explicit

An empty or singleton range is sorted and preserves its occurrences. Assume both child calls meet that contract. A stable linear merge then consumes every occurrence once and returns the sorted union. It does not touch positions outside the parent. The parent contract follows.

Sorted output alone cannot prove preservation. An implementation that replaces every entry with the minimum would be sorted but wrong. The proof and tests need ordering, original identities or counts, and unchanged outside-range values.

## A recursion tree is not a copy tree

The ordinary implementation passes indices into one array and reuses one scratch buffer. It does not allocate two child arrays on every split. There are n-1 internal merges for n>=1 and logarithmic active recursion depth. At any level the merged ranges cover at most n positions, giving O(n log n) total ordinary work and O(n) buffer storage.

Peak live memory is different from total allocation across all calls. Retaining each merge's full-array snapshots changes both. The bounded trace deliberately records much more than the ordinary algorithm needs.

## Bottom-up is the same combine contract on a different schedule

A width-one run is already sorted. Merge adjacent runs of widths at most one, then two, then four. At the beginning of a pass, every run covered by that schedule is sorted. A final incomplete run is allowed. Merge only when a right run exists, and cap the high bound at n.

There is no recursion stack in that schedule. An array implementation still needs its merge buffer. A linked implementation may instead detach and relink bounded runs using a few pointers, which is why representation changes the space answer.

## Related problems and cautions

Merge sort needs both children before the combine. Binary search usually discards one side and does not merge two answers, so their recurrence is different. Quicksort partitions first and then solves its children; its balance depends on pivot behavior. A name shared with another divide-and-conquer method does not establish identical time or storage.

For reverse-pair counting, each pair belongs either inside one child or across the split. The cross-half test uses already sorted children, counts before merging, and widens arithmetic before doubling. This related practice does not complete the later Count Inversions source row. An ordinary inversion uses a different predicate.

For revision, state the child contract, the shrinking measure, why sizes are balanced and what the combine preserves. Then derive time and live memory separately. See the original [library](../07-sorting-algorithms/src/main/java/atlas/sorting/RangeMerge.java) and [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/RangeMergeTest.java).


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

For [4,1,3,2], midpoint two creates [4,1] and [3,2]. Each midpoint one creates singleton children. Their merges return [1,4] and [2,3]; the final combine chooses 1,2,3,4. The returned array is detached. This small allocation-heavy template makes the induction visible; the main library instead reuses one scratch buffer.

Choose [Medium 148](../solutions/sort-list-bottom-up-148.md) to compare the same merge contract on an iterative linked representation. Choose [Hard 493](../solutions/reverse-pairs-cross-half-493.md) to classify left, right and cross pairs before a combine. [Easy 977](../solutions/sorted-squares-two-frontiers-977.md) needs the frontier idea without a recursion tree. [Practice hints](../problem-sets/merge-sort-practice.md) explain that distinction. Partitioning is an alternative decomposition, not proof that both algorithms have the same worst case or storage.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)

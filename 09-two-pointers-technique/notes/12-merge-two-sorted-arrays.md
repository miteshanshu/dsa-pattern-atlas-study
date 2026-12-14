# Merge two sorted arrays, choose the next safe head

[Chapter](../README.md) | [Repository](../../README.md)

Two sorted inputs let me stop searching for the next output value. The smallest unread value in each input is already at its head. The smaller of those heads must be the next value in the combined order. After I copy it, only that input moves. The other head is still a candidate.

The source maps this lesson to Merge Pointers. The important part is two independent sorted frontiers, not two indices moving at the same speed. [The earlier arrays lesson](../../04-arrays/README.md) teaches the basic operation; this lesson makes its ownership and finality arguments explicit. [Opposite ends](01-opposite-direction-two-pointers.md), [same direction](02-same-direction-two-pointers.md) and [running bounds](11-trapping-rain-water.md) use different reasons for moving.

## When I recognise this pattern

Look for two ordered streams whose next unconsumed values can be compared. The output must preserve all occurrences, and a consumed prefix never becomes relevant again. Records, sorted event logs and sorted runs fit. Two unsorted arrays do not satisfy the head-minimum argument. Sorting them first changes the task cost and may change original index information.

Merging is not union or deduplication. Equal values still represent two occurrences. It is not pair-sum search either: pair-sum can discard ranges without output, while a merge must account for every item.

## A correct baseline

Concatenate both inputs and sort the new array. It works because sorting orders the complete multiset, but it ignores the order already present. For N=m+n keys this costs O(N log(N+1)) time and O(N) output storage. Extra sorting workspace depends on the selected sort, so do not call the whole baseline constant-space. The Java 17 primitive Arrays.sort contract orders numbers; object stability is a separate promise.

When the answer must live in the first array, a second baseline inserts right-input values into the meaningful prefix and shifts larger keys. [MergeFrontiers.shiftIntoPrefix](../src/main/java/atlas/twopointers/MergeFrontiers.java) is correct and checks all inputs before mutation. It costs O(m+n+mn) time, O(1) auxiliary storage and n plus the cross-input inversion count in assignments. Calling this unsafe just because it writes forward would be wrong. Forward writes need either safe consumed storage or deliberate shifts.

## Forward output invariant

Before each comparison, out [0..k) is the stable merge of left [0..i) and right [0..j), and k=i+j. Every unread key is at least the last emitted key. Each unread suffix is sorted, so its head is its minimum. Choosing the smaller head cannot skip a smaller unread value. Equality chooses the left head, matching the conceptual left-then-right input order.

One pointer advances each time, so the remaining count m+n-i-j decreases by one. When one input ends, the other suffix is already ordered and can be copied without comparisons. There is no need to keep comparing with an exhausted input or to invent a sentinel such as Integer.MAX_VALUE, which is itself a legal key.

## Java 17 template

This standalone class trusts nonnull sorted inputs. It returns a fresh array, allows both arguments to be the same read-only array, and uses checked combined length. The checked [library](../src/main/java/atlas/twopointers/MergeFrontiers.java) additionally validates nondecreasing order and reports merge-only key comparisons and writes. Validation is not hidden inside those counters.

```java
/** Java 17. Inputs are nonnull, nondecreasing arrays; both are read-only. */
public final class StableMergePointers {
    private StableMergePointers() {}

    public static int[] merge(int[] left, int[] right) {
        int[] out = new int[Math.addExact(left.length, right.length)];
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) out[k++] = left[i++];
            else out[k++] = right[j++];
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
        return out;
    }
}
```

## Concrete states

For left=[1,4,4,10] and right=[2,4,9], the emitted sources are L,R,L,L,R,R,L. After output [1,2,4,4], i=3,j=1,k=4. The unread heads are 10 and 4, so the next value is the right 4. At i=3,j=3, right is exhausted; copy 10. Final output is [1,2,4,4,4,9,10]. Duplicate 4 s survive in stable source order. The [full ledger](../worked-examples/merge-frontier-ledger.md) also traces the destructive backward contract.

## Direction depends on destination ownership

Fresh output has no unread input to overwrite. A first array with spare tail slots does. Naively writing a smaller right head into its front can destroy a left head before that head is consumed. Filling from the end avoids that collision because the maximum unread value is at one of the tails. [The ownership guide](../patterns/merge-pointer-ownership.md) proves k-i=j+1 while right values remain. Arbitrary overlapping adjacent ranges without spare slots are a different in-place merge problem.

## Costs and boundary behaviour

Fresh output is Theta(m+n) time, including validation in the checked API, and Theta(m+n) returned storage with O(1) other state. With both inputs nonempty, key comparisons are at most m+n-1. If one input is empty there are zero merge comparisons, but writing the output still takes linear time. A materialized answer cannot be sublinear in its length.

Backward merge uses O(1) auxiliary state inside supplied storage, excluding the caller's destination. It performs between n and m+n assignments and at most m+n-1 key comparisons for nonempty inputs. Its checked API still validates m+n meaningful keys even if n=0 and the write loop ends immediately. Do not describe that checked early-stop call as constant-time.

Empty, singleton, negative, duplicate and full-int keys all work. Null checked inputs fail. Unsorted meaningful prefixes, bad lengths, too little capacity and destructive source aliasing are rejected before writing. Spare cells can contain any int, including zero or a sentinel-looking value. Only m,n define meaningful data. Cells after m+n remain unchanged. Allocation can still fail even when a combined length fits int.

## Selection and failure conditions

The [comparison guide](../comparisons/merge-frontiers-versus-other-pointers.md) separates merge output, set operations, interval overlap and path switching. [Easy 88, Medium 986 and Hard 1537](../problem-sets/merge-frontier-practice.md) use these boundaries. Problem 4 asks for logarithmic median selection, so merging everything is only its baseline, not its final compliant solution.

## Revision and interview answers

Why can I consume only one head? That head is no larger than either unread minimum. The other minimum has not been output and must remain available.

Why does a merge need tail loops? A comparison ends when either input ends, not when both have been emitted. Remaining values are already sorted but still need storage.

Why does stable equality reverse in a backward merge? I am choosing the last output occurrence. A right-input tie belongs later, so I place it first from the back. Choosing left on ties there reverses source precedence.

Why not subtract keys to compare? Full-int differences can overflow. Direct <= and > express the order without arithmetic.

Before moving on, derive the prefix invariant, state the destination contract, explain tie direction, account for every occurrence and include validation/output storage in complexity. Later sorted-squares and partition rows remain separate.


## Diagram

![Diagram: 12-merge-two-sorted-arrays](../diagrams/12-merge-two-sorted-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["While both suffixes remain<br/>Compare current heads"] --> B["Emit smaller head<br/>Left wins equal keys"]
 B --> D["Advance only its input<br/>Repeat while both remain"]
 D --> E["After comparison loop<br/>Copy remaining suffix"]
 E --> F["All occurrences emitted<br/>No unread head discarded"]
```

</details>

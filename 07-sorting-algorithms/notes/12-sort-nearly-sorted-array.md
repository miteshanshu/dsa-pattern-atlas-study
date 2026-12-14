# Sort Nearly Sorted Array

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## A small displacement gives a small search boundary

Suppose every value started at most k positions from where it belongs in ascending order. For `6, 5, 3, 2, 8, 10, 9` with k=3, the first output must be among the first four values. The 2 cannot be hidden any farther right. After taking 2, I admit 8 and choose the next minimum from `6, 5, 3, 8`.

This is not a different ordering rule. The result is still ordinary ascending order. The extra promise tells me how much unseen input could contain the next answer. A min heap keeps the least value among those candidates without sorting the entire candidate set after every output.

Read [insertion sort](03-insertion-sort.md), [heap sort](06-heap-sort.md), [comparator ordering](11-sort-by-multiple-conditions.md) and [complexity](../../02-time-and-space-complexity/README.md) first. Displacement is distance between an original index and its target sorted index. A candidate frontier is the set already read but not emitted. A heap exposes its minimum, not a sorted iteration order.

![Diagram: 12-sort-nearly-sorted-array](../diagrams/12-sort-nearly-sorted-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 6, 5, 3, 2, 8, 10, 9<br/>Promised displacement k = 3"] --> B["Read first four candidates<br/>Logical minimum is 2"]
 B --> C["Emit 2, then admit 8<br/>Next candidates: 3, 5, 6, 8"]
 C --> D["Emit 3, then admit 10<br/>Read frontier advances once"]
 D --> E["Every value enters and leaves once<br/>Drain to 2, 3, 5, 6, 8, 9, 10"]
```

</details>

## State exactly what is promised

The source row maps this problem to Min Heap. The direct [GFG problem](https://www.geeksforgeeks.org/problems/nearly-sorted-1587115620/1) guarantees at most k positions of displacement. The native task mutates an int array. It has positive values and 0<=k<n. The reusable library accepts all signed ints, empty arrays and any nonnegative k, clamping its candidate width to n without overflowing k+1. A negative k is rejected before mutation; null is rejected.

Equal values do not have observable identity in an int array. For reasoning and generated tests, `hasStableDisplacementAtMost` assigns equal values their original occurrence order. It compares original indices against ranks sorted by value then original index. This makes the duplicate-rank convention explicit. That checker costs a general sort and O(n) extra space. It is optional, separate from the fast method, and is not called by `sortInPlace` or `sortedCopy`.

The heap methods trust the promise. They do not silently verify or repair it. For `3, 2, 1` and k=1, they produce `2, 1, 3`, not a fully sorted array. The actual minimum arrives too late. Use the general sorting reference when the displacement promise is unknown. k=0 means the input is already sorted under the promise, not that every arbitrary array can be sorted with no candidate lookahead.

## Start with approaches that do not exploit the bound

A general comparison sort is the clean reference: clone the input, call `Arrays.sort`, compare its result. It works without a displacement guarantee. Its usual O(n log n) time does not shrink with k. Do not copy a blanket O(1) auxiliary-space claim for every platform sorting routine. The reference itself allocates an n-element result copy, regardless of the sort's internal workspace.

Insertion sort is another useful comparison. It keeps a sorted prefix and shifts larger earlier values. Its exact work follows the number of inversions plus the outer scan. Under the stable displacement bound, an inverted pair at original indices i < j has target ranks r_i > r_j. Since r_i <= i+k and r_j >= j-k, it follows that j-i < 2k. Each index can therefore start only O(k) inversions, giving O(n·k) such pairs, so an O(n·(k+1)) bound is safe. Already sorted input takes O(n); arbitrary input can take O(n²). The heap trades shifts for logarithmic candidate selection. For tiny k, insertion's simple contiguous work can still be attractive. No universal fastest claim is made.

## Maintain only the candidates that can be next

Let h=min(n,k+1), computed safely. Read the first h values into a min heap. Repeatedly remove its minimum, write that value to the next output position, and admit one unread value if one remains. Finally the same loop drains the remaining heap.

Before output position p, input through index min(n-1,p+k) has been read. Among values not already emitted, the next required minimum must have an original index no larger than p+k: otherwise reaching sorted position p would exceed the promised displacement. It is therefore already in the heap. Removing the heap minimum emits the right value. Admitting the next unread item restores this frontier for p+1. Induction gives the whole ascending result.

The heap's iteration order is irrelevant. Repeated `remove` operations supply ascending outputs under the promise; a for-each traversal of PriorityQueue does not.

## Dry run the read and write frontiers

The [actual ledger](../worked-examples/displacement-frontier-ledger.md) follows k=3 and `6, 5, 3, 2, 8, 10, 9`. Initial candidates are logically `2, 3, 5, 6`. Remove 2, then admit 8. Remove 3, admit 10. Remove 5, admit 9. No unread input remains, so remove 6, 8, 9, 10.

For in-place mutation, the read index starts at h. Whenever another unread item exists, read is strictly greater than write, even at k=0 where h=1. Writing the output therefore cannot overwrite that unread value. The heap already owns the value from the current write slot. This is why the compact mutation loop is safe; it is not permission to overwrite arbitrary unbuffered slots.

## Runnable Java 17

The [compiled library](../src/main/java/atlas/sorting/DisplacementHeap.java) separates trusted-promise sorting, a general reference, insertion reference, the explicit expensive displacement checker and a bounded immutable trace. `sortedCopy` owns its returned array and leaves the input unchanged. `sortInPlace` writes the caller's array and uses a heap as extra storage. Calling it in-place does not mean O(1) workspace.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;

/** Value sorting under a promised maximum displacement. Does not verify the promise. */
public final class DisplacementHeap {
    private DisplacementHeap() { }
    public record Step(int outputIndex, List<Integer> candidatesAscending, int emitted,
                       List<Integer> outputPrefix) {
        public Step {
            candidatesAscending = List.copyOf(candidatesAscending);
            outputPrefix = List.copyOf(outputPrefix);
        }
    }
    public record Trace(List<Integer> result, List<Step> steps) {
        public Trace { result = List.copyOf(result); steps = List.copyOf(steps); }
    }

    public static int[] sortedCopy(int[] input, int k) {
        check(input, k);
        int[] copy = input.clone();
        sortInPlace(copy, k);
        return copy;
    }

    public static void sortInPlace(int[] values, int k) {
        check(values, k);
        int width = width(values.length, k);
        if (width == 0) return;
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        for (int i = 0; i < width; i++) candidates.offer(values[i]);
        int read = width;
        for (int write = 0; write < values.length; write++) {
            int next = candidates.remove();
            // The read frontier is strictly beyond write, including when k is zero.
            values[write] = next;
            if (read < values.length) candidates.offer(values[read++]);
        }
    }

    /** General reference: no displacement promise required. */
    public static int[] generalSortReference(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] copy = input.clone(); Arrays.sort(copy); return copy;
    }

    /** Stable original-rank definition for equal values; sorting makes this O(n log n). */
    public static boolean hasStableDisplacementAtMost(int[] input, int k) {
        check(input, k);
        Integer[] originalIndices = new Integer[input.length];
        for (int i = 0; i < input.length; i++) originalIndices[i] = i;
        Arrays.sort(originalIndices, Comparator.comparingInt((Integer i) -> input[i])
                .thenComparingInt(Integer::intValue));
        for (int rank = 0; rank < originalIndices.length; rank++)
            if (Math.abs((long) originalIndices[rank] - rank) > k) return false;
        return true;
    }

    /** General insertion sort alternative, not an O(n log k) implementation. */
    public static int[] insertionReference(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] copy = input.clone();
        for (int i = 1; i < copy.length; i++) {
            int value = copy[i], j = i;
            while (j > 0 && copy[j - 1] > value) { copy[j] = copy[j - 1]; j--; }
            copy[j] = value;
        }
        return copy;
    }

    /** Snapshots sort candidate copies for teaching, not the heap's internal array. */
    public static Trace trace(int[] input, int k) {
        check(input, k);
        if (input.length > 48) throw new IllegalArgumentException("Trace accepts at most 48 values");
        PriorityQueue<Integer> candidates = new PriorityQueue<>();
        int read = width(input.length, k);
        for (int i = 0; i < read; i++) candidates.offer(input[i]);
        List<Integer> output = new ArrayList<>();
        List<Step> steps = new ArrayList<>();
        while (!candidates.isEmpty()) {
            List<Integer> view = new ArrayList<>(candidates); view.sort(Integer::compare);
            int emitted = candidates.remove(); output.add(emitted);
            steps.add(new Step(output.size() - 1, view, emitted, output));
            if (read < input.length) candidates.offer(input[read++]);
        }
        return new Trace(output, steps);
    }

    private static int width(int n, int k) { return k >= n ? n : k + 1; }
    private static void check(int[] input, int k) {
        Objects.requireNonNull(input, "input");
        if (k < 0) throw new IllegalArgumentException("Negative displacement");
    }
}
```

Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.DisplacementHeapDemo` after the root Maven build. The demo prints real candidate snapshots and preserves its original array. Snapshot candidates are sorted copies for readability, not a claim about the heap's backing-array layout.

## Costs, including the small-bound cases

For n values and h=min(n,k+1), heap construction here uses repeated offers, at most O(h log(h+1)). Each value enters and leaves once, so total time is O(n log(h+1)). This form remains meaningful at k=0: h=1 and the scan is O(n), not O(n log 0). Empty input takes constant work. The heap holds at most h values, so extra live storage is O(h). `sortedCopy` also returns an O(n) array. `sortInPlace` does not allocate that result array, but its heap can still use O(n) space when k is large.

`hasStableDisplacementAtMost` sorts n boxed original indices and takes O(n log n) time and O(n) workspace. Its cost must not be advertised as part of the heap's smaller-k bound. `insertionReference` returns a copy and can be quadratic on arbitrary input.

The trace accepts at most 48 values before snapshot construction. Each step sorts a candidate copy and copies the output prefix. Its extra time is O(n·h*log(h+1)+n²), and retained snapshots use O(n·h+n²) values. These are bounded teaching costs, not the ordinary sort's O(h) space. List copies and records make retained snapshots detached and unmodifiable.

## Recognition, limits and nearby patterns

A stated maximum displacement is the clue for [the bounded frontier](../patterns/bounded-displacement-frontier.md). Sorted runs use [one live head per run](../comparisons/displacement-versus-run-frontiers.md) instead. A nearly sorted array is not a collection of independently sorted runs. Do not choose a heap window merely because the input looks close to sorted. A single tiny value far to the right can break it.

A max heap in the Easy stone problem chooses the largest items and may reinsert a new one. A k-way merge heap chooses the smallest current run head. They share heap operations, but their proof of candidate completeness is different. The following Merge K Sorted Arrays source row still needs its own treatment; these examples do not complete it.

## Edges, practice and revision

Check empty and singleton arrays, k=0, k>=n, Integer.MAX_VALUE k, duplicate values, signed extremes, mutation ownership and the false-promise counterexample. Avoid calculating k+1 before checking for overflow. Avoid comparator subtraction and relying on PriorityQueue iteration for sorted output. Do not call a linear heapify routine implemented by repeated offers. Do not include optional promise checking while quoting only the heap's time.

The [practice route](../problem-sets/nearly-sorted-practice.md) has Easy 1046 as a limited heap warm-up, direct Medium GFG Nearly Sorted, and Hard 23 as a different frontier application. Every solution states its own grammar, numeric bounds and ownership. No online acceptance or personal solving history is claimed.

For revision: explain why h is k+1 rather than k, identify the read frontier before each emission, prove writes cannot destroy unread values, and give a counterexample when the promise fails. Why does k=0 remain linear? Why is the optional checker not free? Why does the trace need a different space bound? When would insertion sort or a general sort be the clearer choice?

# Merge Sort

![Diagram: 04-merge-sort](../diagrams/04-merge-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Split 4,1,3,2 into contiguous halves"]
    N1["Sort children: 1,4 and 2,3"]
    N2["Copy each merged range to shared buffer"]
    N3["Choose smaller unread head; left wins ties"]
    N4["Return 1,2,3,4; preserve every occurrence"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

Merge sort separates two jobs. I first reduce an unsorted range to smaller ranges. Once both children are sorted, I combine them by choosing between their current unread values. The split controls the recursion depth. The merge controls correctness, stability and most of the movement.

The source maps this row to **Divide and Conquer** and **Two-Pointer Merge**. Neither phrase is enough on its own. Splitting without a correct combine step does not sort anything. A two-pointer merge cannot repair arbitrary unsorted halves. Their preconditions and proofs have to meet.

[Sorting chapter](../README.md) · [Divide and conquer](../../patterns/balanced-range-decomposition.md) · [Two-pointer merge](../../patterns/sorted-frontier-merge.md) · [Actual trace](../../worked-examples/merge-range-ledger.md)

## Why local insertion eventually becomes expensive

Insertion sort keeps a sorted consumed prefix, then makes room for one new value. On reverse input it repeatedly shifts most of that prefix. A binary search can find the insertion point quickly but cannot remove those shifts in a flat array.

Merge sort changes the schedule. Instead of inserting each value separately into a growing prefix, it sorts two comparable-sized groups and merges them in one linear traversal. Every value participates in only a logarithmic number of levels. This trades a reusable linear buffer for a better worst-case time bound.

I use half-open ranges [lo, hi). Their length is hi-lo. Length below two needs no work. The midpoint lo+(hi-lo)/2 separates [lo,mid) from [mid,hi), with neither overlap nor a missing occurrence. Only the index range is divided. No new child arrays are allocated by the ordinary implementation.

## Prove the recursive structure

The base case contains zero or one value and is already sorted. For a longer range, each child is strictly smaller. Assume each recursive call sorts its child and preserves exactly its occurrences. The parent then receives two sorted adjacent ranges. A correct merge returns their ordered union without changing values outside the parent range. This establishes both order and occurrence preservation for the parent.

The balance matters for cost. Repeatedly splitting off one value and merging it back would still admit a correctness proof, but its total work could be quadratic. Here the largest child has at most the ceiling of half the parent's length, so the depth is logarithmic.

## Prove the two-frontier merge

Copy [lo,hi) into matching positions in a reusable buffer before overwriting the destination. Set left=lo and right=mid. Before writing out, the unread parts of each buffer half remain sorted. The output prefix contains exactly the consumed occurrences, in sorted order.

If one half is exhausted, its competitor is the only possible next source. Otherwise, the smaller current head is the smallest remaining value across both halves. Write it and advance only that side. The other unread values and their order stay unchanged. Each step consumes one occurrence, so exactly hi-lo writes finish the merge.

The buffer is a correctness device as well as a space cost. Writing into the same array that supplies unread values can destroy a future input before it is selected. A pointer comparison alone does not solve that aliasing problem. A backward merge into spare destination slots is a different contract, as in the earlier Easy 88 example.

## Stability comes from one branch

When the two heads have equal keys, choose the left head. Those occurrences came from an earlier contiguous part of the original array. Recursive stability preserves order within each half, and left-first ties preserve order across the split. Together these give stable sorting.

Choosing the right head on equality still sorts primitive values correctly. It can reverse equal-key records. That is why the tests keep tagged object identities instead of checking only repeated integers. Stability also depends on splitting contiguous ranges: an alternating list split is useful in some proofs, but equal-key records can change relative order across its noncontiguous halves. It is not silently substituted here.

## Original complete Java 17 library

The [compiled library](../src/main/java/atlas/sorting/RangeMerge.java) implements plain top-down sorting, an explicit ordered-boundary adaptation, bottom-up sorting and a stable tagged copy. Int sorting mutates the supplied array. The tagged copy preserves the caller's array and returns the same immutable record references in stable order. It rejects null arrays and null tagged entries.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Sorted adjacent ranges are the precondition, not the result of the merge loop. */
public final class RangeMerge {
    private RangeMerge() { }
    public record Work(long comparisons, long bufferWrites, long arrayWrites, long merges,
                       long skippedMerges) { }
    public record Tagged(int key, int identity) { }
    public record Step(int lo, int mid, int hi, List<Integer> before,
                       List<Integer> after, boolean skipped) {
        public Step { before = List.copyOf(before); after = List.copyOf(after); }
    }
    public record Trace(Work work, List<Step> steps, List<Integer> result) {
        public Trace { steps = List.copyOf(steps); result = List.copyOf(result); }
    }
    private static final class Counter {
        long comparisons, bufferWrites, arrayWrites, merges, skipped;
        Work result() { return new Work(comparisons, bufferWrites, arrayWrites, merges, skipped); }
    }
    public static Work topDown(int[] values) { return sort(values, false, null); }
    public static Work adaptive(int[] values) { return sort(values, true, null); }
    public static Trace trace(int[] values) {
        Objects.requireNonNull(values);
        if (values.length > 64) throw new IllegalArgumentException("trace limit is 64 values");
        List<Step> steps = new ArrayList<>();
        Work work = sort(values, false, steps);
        return new Trace(work, steps, snapshot(values));
    }
    private static Work sort(int[] a, boolean skipOrdered, List<Step> steps) {
        Objects.requireNonNull(a);
        int[] buffer = new int[a.length];
        Counter c = new Counter();
        split(a, buffer, 0, a.length, skipOrdered, c, steps);
        return c.result();
    }
    private static void split(int[] a, int[] buffer, int lo, int hi, boolean skipOrdered,
                              Counter c, List<Step> steps) {
        if (hi - lo < 2) return;
        int mid = lo + (hi - lo) / 2;
        split(a, buffer, lo, mid, skipOrdered, c, steps);
        split(a, buffer, mid, hi, skipOrdered, c, steps);
        if (skipOrdered) {
            c.comparisons++;
            if (a[mid - 1] <= a[mid]) { c.skipped++; return; }
        }
        List<Integer> before = steps == null ? null : snapshot(a);
        merge(a, buffer, lo, mid, hi, c);
        if (steps != null) steps.add(new Step(lo, mid, hi, before, snapshot(a), false));
    }
    private static void merge(int[] a, int[] buffer, int lo, int mid, int hi, Counter c) {
        System.arraycopy(a, lo, buffer, lo, hi - lo);
        c.bufferWrites += hi - lo;
        c.merges++;
        int left = lo, right = mid;
        for (int out = lo; out < hi; out++) {
            if (left == mid) a[out] = buffer[right++];
            else if (right == hi) a[out] = buffer[left++];
            else {
                c.comparisons++;
                if (buffer[left] <= buffer[right]) a[out] = buffer[left++];
                else a[out] = buffer[right++];
            }
            c.arrayWrites++;
        }
    }
    public static Work bottomUp(int[] a) {
        Objects.requireNonNull(a);
        int n = a.length;
        int[] buffer = new int[n];
        Counter c = new Counter();
        // Long bounds keep both doubled width and the last partial run safe.
        for (long width = 1; width < n; width *= 2) {
            for (long start = 0; start + width < n; start += 2 * width) {
                int lo = (int) start, mid = (int) (start + width);
                int hi = (int) Math.min(start + 2 * width, n);
                merge(a, buffer, lo, mid, hi, c);
            }
        }
        return c.result();
    }
    public static Tagged[] stableCopy(Tagged[] input) {
        Objects.requireNonNull(input);
        // Validate every entry before sorting the detached reference array.
        for (Tagged item : input) Objects.requireNonNull(item);
        Tagged[] result = input.clone();
        tagged(result, new Tagged[result.length], 0, result.length);
        return result;
    }
    private static void tagged(Tagged[] a, Tagged[] buffer, int lo, int hi) {
        if (hi - lo < 2) return;
        int mid = lo + (hi - lo) / 2;
        tagged(a, buffer, lo, mid); tagged(a, buffer, mid, hi);
        System.arraycopy(a, lo, buffer, lo, hi - lo);
        int left = lo, right = mid;
        for (int out = lo; out < hi; out++) {
            if (left == mid) a[out] = buffer[right++];
            else if (right == hi) a[out] = buffer[left++];
            else if (buffer[left].key() <= buffer[right].key()) a[out] = buffer[left++];
            else a[out] = buffer[right++];
        }
    }
    private static List<Integer> snapshot(int[] a) {
        return Arrays.stream(a).boxed().toList();
    }
}
```

The bounded trace runs the plain recursive variant and captures each completed merge's full before/after array. It rejects length above 64 before any sort write. Lists are detached and immutable. This output is teaching evidence, not a constant-space debugger.

## Read an actual execution

For [4,1,3,2], the first merge turns [4] and [1] into [1,4]. The second turns [3] and [2] into [2,3]. The final merge compares 1 with 2, 4 with 2, then 4 with 3, and drains 4. There are five key comparisons overall, eight buffer-slot writes and eight destination-slot writes. Copying is not included inside the key-comparison count.

Run `mvn -pl 07-sorting-algorithms -am test` from the repository root, then `java -cp 07-sorting-algorithms/target/classes atlas.sorting.RangeMergeDemo`. The demo prints:

```text
[0,1) + [1,2): [4, 1, 3, 2] -> [1, 4, 3, 2]
[2,3) + [3,4): [1, 4, 3, 2] -> [1, 4, 2, 3]
[0,2) + [2,4): [1, 4, 2, 3] -> [1, 2, 3, 4]
Work[comparisons=5, bufferWrites=8, arrayWrites=8, merges=3, skippedMerges=0]
[1, 2, 3, 4]
ordered adaptive: Work[comparisons=3, bufferWrites=0, arrayWrites=0, merges=0, skippedMerges=3]
```

The ordered adaptive call above happens after the trace sorted the array. It is a second call on [1,2,3,4], not a claim that the original input needed no writes.

## Derive time and storage from this code

For n at least two, plain top-down and bottom-up variants use Theta(n log n) time in all input orders. Each merged range is copied and rewritten even when already ordered. For n a power of two, both copy and destination writes are exactly n log2(n). Sorted input makes half that many ordinary merge-head comparisons. These exact formulas are not promised for every uneven length.

The optional boundary test runs only after both children are sorted. If a[mid-1] <= a[mid], their concatenation is already ordered and the merge can be skipped. On globally sorted input there are n-1 boundary comparisons for n>=1, no merge writes, and linear recursive-call work. Creating the int buffer still costs linear space and initialization. This variant retains the same O(n log n) worst case. Testing original endpoints before sorting the children is not equivalent.

A reusable n-slot buffer gives O(n) peak auxiliary array storage. Top-down adds O(log n) call frames. Bottom-up removes that recursion stack, not the buffer. Its long loop widths prevent doubling and partial-tail arithmetic from overflowing int bounds. The tagged copy has an additional n-reference result array relative to the caller. None of these is an in-place constant-extra-space array sort.

A full-array snapshot before and after each of n-1 merges retains Theta(n squared) values in this trace. It also adds that much capture work. The 64-value guard bounds teaching output; it does not change the sorter's asymptotic memory claim. Allocations can fail. No rollback, thread safety or wall-clock timing guarantee is claimed.

## Recognize the fit and the limit

Use this structure when balanced independent pieces can be solved, and their ordered answers admit a linear combine. It fits stable sorting, ordered stream merging and some cross-half counting tasks. The merge loop also works without recursive sorting when both sources are already sorted under the same order.

Do not apply ordinary array merging when the sources are unsorted, have different comparators, or change during the merge. Do not describe every two-pointer problem as divide and conquer. Squares of a sorted array uses two ordered magnitude fronts but does not need recursive subdivision. A linked list can merge by rewiring nodes instead of copying an array; its storage and ownership analysis is different.

Medium 912 asks for O(n log n) time and the smallest possible space. A linear-buffer implementation demonstrates the time bound, but does not satisfy the strongest space optimization when constant-space heapsort is available. The practice batch therefore uses Medium 148 with an iterative linked merge that meets its constant-extra-space follow-up. This does not complete the later heap or merge-k source rows.

## Validation and revision

Six new JUnit methods check 9841 exhaustive ternary arrays, 3000 seeded full-int arrays, 1500 tagged identity cases, 500 independent trace replays, exact power-of-two work, odd lengths, empty inputs, rejection before writes, immutable output and a 200003-value reverse array. Native practice checks and full repository build records are separate evidence. No online acceptance or personal solve is claimed.

For revision, prove the unread-frontier invariant and then the recursive induction. Explain why left-first ties matter, why a buffer is needed, what the adaptive check actually saves and why bottom-up is still linear-space for arrays. Only source 07.04 is in scope. Later source rows remain unfinished.


## Interview checks and practice

Why is sorted output alone insufficient? Replacing every value with the minimum produces sorted output but loses occurrences. Correctness needs both order and preservation. Why is a sorted boundary insufficient before the recursive calls? In [1,9,2,10], the endpoints look ordered but the middle is not. Why does bottom-up still use linear auxiliary space? It removes frames but still uses the n-slot merge buffer.

What breaks if equal values choose right? With [2A] and [2B], output becomes [2B,2A]. What if one run is empty? Drain the other without comparing missing heads. Which space belongs to the result? A returned copy counts separately from reusable scratch, and retained snapshots count separately from both.

[Practice with hints](../../problem-sets/merge-sort-practice.md) links complete Easy 977, Medium 148 and Hard 493 solutions. The Easy task recognizes two ordered magnitude fronts. The Medium task merges linked runs without a recursive stack. The Hard task uses sorted children for a separate cross-half predicate before merging. None completes a later source row.


[Repository root](../../README.md) | [Sorting chapter](../../07-sorting-algorithms/README.md)

# Count Inversions

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## Count pairs, not untidy positions

In [3, -1, 3, 2, -1], the first 3 is larger than three later values: -1, 2 and -1. The second 3 is larger than two later values, 2 and -1. The 2 is larger than the last -1. That makes six inversions. The equal 3 s do not form one, and neither do the equal -1 s. Different occurrences still count separately when they meet the strict condition.

An inversion is an original index pair i < j with a [i] > a [j]. Both parts matter. Comparing a later large value with an earlier small value does not count. Sorting the input first and then examining it destroys the order that defines the question. I can sort a working copy while counting, but I must explain which pairs each merge accounts for.

Read [merge sort](04-merge-sort.md), [insertion sort](03-insertion-sort.md) and [arrays](../../04-arrays/README.md) first. Merge sort supplies ordered halves. Insertion sort supplies a useful second interpretation: each successful shift over a strictly larger predecessor repairs one inversion. That is not a claim that every key comparison equals one inversion. A failed comparison can stop the search without moving anything.

![Diagram: 14-count-inversions](../diagrams/14-count-inversions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original pairs split into three sets"] --> B["Recurse within each original half<br/>Return count and sorted values"]
 B --> C["Merge sorted halves<br/>Right value beats left suffix"]
 C --> D["Add mid minus left<br/>Equal values choose left, add zero"]
 D --> E["Return child counts plus cross count<br/>Sorted output supports the parent"]
```

</details>

## Start with every original pair

The direct method fixes i, examines every j after i and increments a long counter when a [i] > a [j]. It never sorts or changes the array. There are n(n-1)/2 candidate pairs even when the answer is zero, so the method takes quadratic time on sorted input too. Auxiliary storage is constant. Empty and one-element arrays return zero because no pair exists.

This reference is useful for small independent tests. A large answer does not mean the input itself is large in memory. A descending array of length 100000 has 4999950000 inversions, which exceeds an int. The pair count belongs in long from the first addition. Casting an already-overflowed int expression afterward would be too late. The library compares values directly, avoiding an overflow-prone subtraction comparator.

## Split the original index space

Divide a half-open interval [lo, hi) at mid. Every inversion has exactly one of three forms: both original indices are in the left interval, both are in the right interval, or the first is left and the second is right. These sets do not overlap. Recursion counts the first two sets. The merge must count the cross set and produce a sorted whole for its parent.

Sorting within a half does not move an occurrence across that original split. Therefore every value in the left working half still came from an earlier original position than every value in the right working half. Internal order can change without losing that fact. At a deeper level the same argument applies to its own two original intervals. Each pair first meets across one particular recursive split and is counted there once.

## Why one comparison counts a whole suffix

Suppose the sorted halves are [1, 4, 4] and [2, 4]. With left pointing at 1 and right at 2, take 1 and add nothing. Now 4 > 2. Because the left half is sorted, both remaining 4 s exceed 2. Add mid-left, which is two, and take the right 2. There is no need to inspect those two cross pairs individually.

Next the two current values are both 4. Take the left one and add nothing. The remaining right 4 is not smaller, nor can anything after it be smaller than that left 4. This implementation uses <= for a left win. Using < instead would send a right equal value through the right-win branch and count equal values incorrectly. Stability here is useful reasoning, not a license to count equality.

Keep choosing the smaller current value until one half is exhausted, append the remainder, then copy the merged interval back. Draining the right half adds no new count because no left value remains. Draining the left half adds no new count because no unconsumed right value remains. Earlier right wins already counted the pairs involving right values that moved ahead.

The [merge guide](../patterns/strict-cross-inversion-batches.md) states the invariant. The [worked ledger](../../worked-examples/inversion-batches-ledger.md) follows the six inversions in the opening example through actual compiled batch output. A batch stores working indices and a copied sorted suffix, not the original index identities of every pair.

## Derive the cost from the work

At each recursion depth, the intervals are disjoint and their total length is n. Merging and copying those intervals costs O(n). There are O(log(n+1)) depths, so the implementation takes O(n log(n+1)) time. It does not skip already ordered boundaries; the ordinary merge work still happens on sorted input. The +1 form includes empty and singleton inputs without writing log zero.

One cloned working array and one reusable scratch array take O(n) auxiliary storage. Recursion adds O(log(n+1)) frames. Returning an immutable boxed sorted result adds O(n) output and construction work; it does not make the algorithm in-place. Allocation can fail if the machine lacks memory. The mathematical count fits long for a Java int-indexed array, but that says nothing about whether such an array can actually be allocated.

The teaching trace is a different API. It copies the remaining left suffix each time a right value wins and retains every batch. A descending input can retain quadratic many suffix values, so its worst-case time and retained space are O(n^2). The trace rejects lengths above 48 before allocating its working copy. Do not assign the trace's costs to count(), or hide trace copying inside an O(n log n) promise.

## Runnable Java 17 implementation

The library has a quadratic reference, a fast count, a count with immutable sorted output and a bounded explanatory trace. All accept every signed int and leave input unchanged. Null is rejected; empty arrays are valid. The demonstration prints actual batch records and then prints the unchanged original.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Strict inversions use original positions i < j and values a[i] > a[j]. */
public final class InversionCounter {
    private InversionCounter() {}
    public record Counted(long inversions, List<Integer> sorted) {
        public Counted { sorted = List.copyOf(sorted); }
    }
    /** One cross-pair batch. The left suffix is sorted; its indices are working indices. */
    public record Batch(int lo, int mid, int hi, int leftStart, int rightValue,
                        List<Integer> leftSuffix, long added, long total) {
        public Batch { leftSuffix = List.copyOf(leftSuffix); }
    }
    public record Trace(Counted result, List<Batch> batches) {
        public Trace { batches = List.copyOf(batches); }
    }
    /** O(n^2) time, O(1) auxiliary storage; does not mutate input. */
    public static long quadratic(int[] input) {
        Objects.requireNonNull(input, "input");
        long count = 0;
        for (int i = 0; i < input.length; i++)
            for (int j = i + 1; j < input.length; j++)
                if (input[i] > input[j]) count++;
        return count;
    }
    /** O(n log(n+1)) time, O(n) auxiliary memory, O(log(n+1)) stack. */
    public static long count(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] work = input.clone();
        return mergeCount(work, new int[work.length], 0, work.length, null, new long[1]);
    }
    /** Sorted output is detached and immutable; input remains unchanged. */
    public static Counted counted(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] work = input.clone();
        long count = mergeCount(work, new int[work.length], 0, work.length, null, new long[1]);
        return new Counted(count, boxed(work, 0, work.length));
    }
    /** Teaching only: n <= 48, O(n^2) worst-case retained suffix values. */
    public static Trace trace(int[] input) {
        Objects.requireNonNull(input, "input");
        if (input.length > 48) throw new IllegalArgumentException("trace supports at most 48 values");
        int[] work = input.clone();
        List<Batch> batches = new ArrayList<>();
        long count = mergeCount(work, new int[work.length], 0, work.length, batches, new long[1]);
        return new Trace(new Counted(count, boxed(work, 0, work.length)), batches);
    }
    private static long mergeCount(int[] a, int[] temp, int lo, int hi,
                                   List<Batch> batches, long[] total) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = mergeCount(a, temp, lo, mid, batches, total)
                   + mergeCount(a, temp, mid, hi, batches, total);
        int left = lo, right = mid, out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Taking the left equal value excludes ties from strict inversion counts.
                temp[out++] = a[left++];
            } else {
                long added = mid - left;
                count += added;
                total[0] += added;
                if (batches != null) batches.add(new Batch(lo, mid, hi, left, a[right],
                    boxed(a, left, mid), added, total[0]));
                temp[out++] = a[right++];
            }
        }
        while (left < mid) temp[out++] = a[left++];
        while (right < hi) temp[out++] = a[right++];
        System.arraycopy(temp, lo, a, lo, hi - lo);
        return count;
    }
    private static List<Integer> boxed(int[] a, int lo, int hi) {
        List<Integer> values = new ArrayList<>(hi - lo);
        for (int i = lo; i < hi; i++) values.add(a[i]);
        return values;
    }
}
```

Run `mvn -pl 07-sorting-algorithms -am test` from the root with Java 17. After compilation, run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.InversionCounterDemo`. The [tests](../src/test/java/atlas/sorting/InversionCounterTest.java) compare exhaustive ternary inputs through length seven, random signed values, long-count boundaries and every retained batch with independent pair enumeration.

## Recognise the pattern without overextending it

The clue is an earlier/later pair condition whose cross-half contribution can be grouped after sorting each half. Classic strict inversions fit directly: a smaller right value beats a whole sorted left suffix. The request may use words such as out-of-order pairs or minimum adjacent swaps into nondecreasing order. Explain the pair condition before reaching for a template.

Minimum adjacent swaps equals the strict inversion count when equal values are interchangeable. Each adjacent swap changes the relative order of exactly that adjacent pair. An out-of-order swap removes one inversion, giving a lower bound of the initial count; repeatedly swapping adjacent inversions attains it. This does not describe arbitrary-position swaps, which can repair several inversions at once. It also does not equal the number of positions differing from a sorted copy. The [comparison](../../comparisons/inversions-vs-displacement.md) gives counterexamples.

Some related questions need less work. To check whether every inversion is local, detect any pair at distance at least two using an older-prefix maximum. To return counts for every original position, carry original indices through merges. To count a [i] > 2*a [j], the merge ordering condition and pair condition differ; a separate monotone counting pass with widened multiplication is needed. Reusing mid-left only when the normal merge chooses right is wrong for that scaled condition, especially with negative values.

A Fenwick tree is an alternative that counts seen value frequencies after coordinate compression. It is not a stage after merge counting. The exact source mapping here is Merge Sort Modification; [practice](../problem-sets/inversion-practice.md) develops its distinctions without claiming the later tree topic is complete.

## Edges, mistakes and revision

All-equal data has zero strict inversions. Descending distinct data reaches the maximum. Signed extremes must compare without subtraction. Repeated values represent separate occurrences but ties never contribute. An empty input produces an empty immutable sorted list. Working arrays and retained lists are private copies, not views into the caller's live array. That ownership does not make arbitrary concurrent caller mutation safe during the initial copy.

For revision, explain why right-left is not the batch size. Show what fails if ties choose right. Identify the unique split where a chosen original pair is counted. Predict the answer for [2, 2, 1] and contrast it with the number of misplaced positions. Finally, explain why the capped trace may be quadratic even though count() is not. Only this source row is under review; Quickselect and Wave / Zigzag Sorting remain unfinished.

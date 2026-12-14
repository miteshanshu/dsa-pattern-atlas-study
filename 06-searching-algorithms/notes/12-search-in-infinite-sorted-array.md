# Discover a finite bracket before binary search

[Repository](../../README.md) | [Searching chapter](../README.md)

![Diagram: Discover a finite bracket before binary search](../diagrams/12-search-in-infinite-sorted-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Hidden sorted reader, not an infinite Java array"] --> B["Probe 0, 1, 2, 4, 8 with safe saturation"]
 B --> C["Stop at END or value at least target"]
 C --> D["All positions below low are too small"]
 D --> E["Binary search first qualifying position"]
 E --> F["Read result: present and equal means match"]
```

</details>

A sorted sequence does not need to reveal its length before I can search it. I first probe positions 0,1,2,4,8 and so on until I find a value at least as large as the target, or the reader says the data ended. That gives a finite interval. Binary search then finds the first value at least as large as the target inside it.

## What infinite means here

The source row maps this lesson to Exponential Search + Binary Search. A Java array is finite and exposes length. The useful problem is an indexed reader whose finite length is hidden, or a monotone function that can be evaluated by index. A one-way stream is different: reaching index 1024 may itself require reading the preceding values. Logarithmic probe count is not automatically logarithmic elapsed time.

The earlier [binary search](02-binary-search.md), [lower bound](05-lower-bound.md) and [upper bound](06-upper-bound.md) explain interval shrinkage and duplicate boundaries. This lesson adds the missing upper bound. The [pattern](../../patterns/exponential-bracketing-then-lower-bound.md) separates the two invariants, and the [reader contract](../../explanations/unknown-size-reader-and-termination.md) explains end-of-data and finite machine indices.

The core reader returns OptionalInt.of(value) for a present element and OptionalInt.empty() after the hidden length. The sequence is stable and nondecreasing. Valid element indices are nonnegative and below length; length is at most Integer.MAX_VALUE, so that final index is always END. There are no holes and data never reappears after END. All int values, including Integer.MAX_VALUE, are legal data. A tagged END avoids confusing a real maximum value with missing data.

## Start with the linear baseline

Read index 0, then 1, then 2 until a value is at least target or END occurs. Return that index as the insertion position. If its present value equals target, it is the first match; otherwise the target is absent. The inspected prefix contains only values below target. For insertion position p, this uses p+1 reads and constant working space.

A finite reader always reaches END. A genuinely infinite constant sequence of zeros searched for 1 never reaches a value at least 1. Neither linear scanning nor doubling can prove absence in that model. A termination promise or a finite domain is part of the problem, not an implementation detail.

## Expand without losing an earlier duplicate

Read 0 first. If it already satisfies the stopping condition, return 0. Otherwise low=1 and high=1. Every index below low is now known to contain a value below target.

Probe high. If it is present and below target, set low=high+1 and double high. If doubling would exceed the int range, set high=Integer.MAX_VALUE instead. Do not use an overflowing left shift. A high probe at END, or at a value greater than or equal to target, closes the bracket.

The invariant is that the first qualifying position has not been discarded: all positions below low are too small, while a qualifying high is an inclusive upper bound. Equality stops expansion rather than returning high immediately. There may be an earlier equal value inside the bracket.

## Binary search the first qualifying position

While low<high, use mid=low+(high-low)/2. If mid is END or its value is at least target, keep mid by assigning high=mid. Otherwise assign low=mid+1. Every step shortens the inclusive interval and preserves its first qualifying position. When low==high, it is the lower bound, including hidden length when target exceeds all values.

For firstIndexOf, read that position once more and require a present equal value. An END is never a match. The [worked trace](../../worked-examples/unknown-size-bracket-and-first-match.md) follows target 9 through a finite reader and shows why duplicates require lower-bound search.

## Compiled implementation

This is the complete Java 17 core. It does not copy or validate an arbitrary reader because scanning the whole source would defeat the probe bound. Use checkedArray when full order validation and a defensive snapshot are wanted, and count its linear setup separately.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Stable nondecreasing indexed data of hidden finite length, at most MAX_VALUE. */
public final class UnknownSizeSearch {
    private UnknownSizeSearch() { }
    /** Present for 0 <= index < length; empty thereafter, including MAX_VALUE. */
    @FunctionalInterface public interface Reader { OptionalInt read(int index); }
    public record Probe(String phase, int low, int high, int index,
                        OptionalInt value) {
        public Probe { Objects.requireNonNull(value, "value"); }
    }
    public record Trace(int insertionIndex, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }

    /** First value >= target, or the hidden length. No whole-input validation. */
    public static int lowerBound(Reader reader, int target) {
        return search(reader, target, null);
    }
    public static Trace trace(Reader reader, int target) {
        List<Probe> probes = new ArrayList<>();
        int result = search(reader, target, probes);
        return new Trace(result, probes);
    }
    public static int firstIndexOf(Reader reader, int target) {
        int index = lowerBound(reader, target);
        OptionalInt value = read(reader, index);
        return value.isPresent() && value.getAsInt() == target ? index : -1;
    }
    private static int search(Reader reader, int target, List<Probe> probes) {
        Objects.requireNonNull(reader, "reader");
        int low = 0, high = 0;
        OptionalInt value = read(reader, 0);
        record(probes, "expand", low, high, high, value);
        if (atLeast(value, target)) return 0;
        low = 1; high = 1;
        while (true) {
            value = read(reader, high);
            record(probes, "expand", low, high, high, value);
            if (atLeast(value, target)) break;
            if (high == Integer.MAX_VALUE)
                throw new IllegalArgumentException("reader exceeds index domain");
            low = high + 1;
            high = high > Integer.MAX_VALUE / 2 ? Integer.MAX_VALUE : high * 2;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            value = read(reader, mid);
            record(probes, "binary", low, high, mid, value);
            if (atLeast(value, target)) high = mid;
            else low = mid + 1;
        }
        return low;
    }
    /** O(p+1) reads, constant auxiliary space. */
    public static int linearLowerBound(Reader reader, int target) {
        Objects.requireNonNull(reader, "reader");
        for (long i = 0; i <= Integer.MAX_VALUE; i++)
            if (atLeast(read(reader, (int) i), target)) return (int) i;
        throw new IllegalArgumentException("reader exceeds index domain");
    }
    /** Defensive copy and complete order validation cost O(n) before any search. */
    public static Reader checkedArray(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] copy = values.clone();
        for (int i = 1; i < copy.length; i++)
            if (copy[i - 1] > copy[i]) throw new IllegalArgumentException("not sorted");
        return index -> {
            if (index < 0) throw new IndexOutOfBoundsException(index);
            return index < copy.length ? OptionalInt.of(copy[index]) : OptionalInt.empty();
        };
    }
    private static boolean atLeast(OptionalInt value, int target) {
        return value.isEmpty() || value.getAsInt() >= target;
    }
    private static OptionalInt read(Reader reader, int index) {
        return Objects.requireNonNull(reader.read(index), "reader result");
    }
    private static void record(List<Probe> probes, String phase, int low,
                               int high, int index, OptionalInt value) {
        if (probes != null) probes.add(new Probe(phase, low, high, index, value));
    }
}
```

Null readers, null arrays and null OptionalInt results fail with NullPointerException. checkedArray rejects descending neighbours before returning a reader. Its snapshot does not share caller storage. Empty arrays are valid. Negative direct indices on that snapshot fail. Core search only issues nonnegative indices. A reader that still reports a too-small value at Integer.MAX_VALUE violates the finite index contract and is rejected. Arbitrary unsorted, changing or hole-filled readers are unsupported, not silently validated. This code adds no synchronization; do not change the data during a search.

## Count reads rather than pretending every source is an array

If p is the first qualifying position, exponential discovery and binary search use O(log(p+2)) reader calls, including p=0. Each expansion doubles the index until the final saturating step; binary search halves an interval of comparable size. firstIndexOf adds one read. Search keeps O(1) auxiliary state. Trace retains O(log(p+2)) probe records instead. A retained checkedArray reader also retains its O(n) snapshot.

For a finite hidden length n, worst-case probe count is O(log(n+2)). If each read costs C, the search cost is O(C log(p+2)); expensive or variable reads must be accounted for directly. checkedArray costs O(n) time and O(n) storage before search. Its combined construction-plus-search cost is linear, not logarithmic. The [comparison](../../comparisons/unknown-size-bracketing-versus-known-length.md) separates this from ordinary known-length search.

## Cases that break casual implementations

Empty data must return insertion 0 and no exact match. Test a singleton, target below the first value, target above all data, missing interior values, long runs of duplicates, all int extremes, exact powers of two, a lower bound just after a power of two, and a virtual reader near Integer.MAX_VALUE. Real maximum-valued elements must not be mistaken for END. The fast core must not scan the reader to check sortedness. Catching every exception as END would hide network failures and programming errors.

Sorting first changes the input and requires reading it all. Interpolation search needs stronger distribution assumptions and is a separate source row, not a replacement here. Doubling an index in a linked list does not give constant-time random access. A fixed giant upper bound may work under a known official cap, but it does not explain discovering an unknown bound.

## Practice and revision

[Verified practice](../../problem-sets/unknown-size-search-practice.md) includes the premium 702 reference with its access caveat, free 704 and 35 exercises for the second phase, and a local hidden-reader exercise for the complete pattern. The [original solutions](../../solutions/unknown-size-search-704-and-35.md) keep official known-array signatures separate. No online acceptance is claimed.

For revision, state the reader contract, derive the first qualifying predicate, show that expansion has not skipped an earlier match, and prove binary interval shrinkage. Explain why an infinite zero sequence searched for 1 has no finite absence proof. Why does Integer.MAX_VALUE need a tag? What changes when a read costs a network round trip? Why must duplicate equality narrow left instead of returning the first probed match?

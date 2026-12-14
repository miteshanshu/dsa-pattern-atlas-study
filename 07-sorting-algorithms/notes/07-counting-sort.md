# Counting Sort

![Diagram: 07-counting-sort](../diagrams/07-counting-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keys: 2, -1, 2, 0, -1"] --> B["Offset by -1: buckets 0 through 3"]
 B --> C["Frequencies: 2, 1, 0, 2"]
 C --> D["Exclusive starts: 0, 2, 3, 3"]
 D --> E["Forward input scan takes next slot of its key"]
 E --> F["Original indices: 1, 4, 3, 0, 2"]
 F --> G["Sorted: -1, -1, 0, 2, 2; equal labels stay ordered"]
```

</details>

Counting sort replaces repeated comparisons with direct addresses. If every key belongs to a small known integer interval, a counter for each possible key tells me how many records belong in each part of the output. Prefix sums turn those counts into disjoint destination ranges.

The interval matters more than the number of distinct keys. Two values can still need an impossible counter array if their gap covers the full int domain. I check the range before choosing this pattern.

Read [array indices](../../04-arrays/README.md), [complexity](../../02-time-and-space-complexity/README.md), [insertion sort](03-insertion-sort.md) and [merge sort](04-merge-sort.md) first. Source page 6 maps **Frequency Counting** and **Prefix Sum** to this row. The [frequency guide](../../patterns/bounded-key-frequencies.md) and [prefix destination guide](../../patterns/exclusive-prefix-destinations.md) teach them separately. They do not complete later Radix Sort, Bucket Sort or Sort by Frequency rows.

## Recognise a suitable domain

The useful clues are integer keys, a small bounded interval, many repeated keys and a need to group or sort records by that key. Let R be maximum minus minimum plus one. The usual time is O(n + R), not automatically O(n). If R is O(n), this is linear in n. If R is a billion for ten records, comparison sorting is more sensible.

This does not contradict a comparison-sorting lower bound. The algorithm learns a bucket address directly from a key; it is not restricted to asking pairwise less-than questions. It does not accept an arbitrary comparator, sparse strings or unconstrained real-valued keys.

Stability matters when records carry names, positions or another already-ordered field. Merely printing each key as many times as its count reconstructs sorted integer values, but loses record identity. This library returns original input indices so callers can reorder complete records without detaching keys from their payloads.

## Baseline and the work being removed

Insertion sort is a useful baseline. It moves each key left across larger keys, with O(n squared) worst-case work and O(1) extra array workspace. Stable merge sort gives O(n log n) time with O(n) auxiliary records. Both work across large or non-dense ordered domains.

Counting every possible key by scanning the full input separately costs O(nR). One histogram pass removes those repeated scans. Computing a destination for every record by counting all smaller input records is another quadratic baseline. Prefix sums compute all bucket boundaries in O(R), then each record takes its next available position in O(1).

## Three meanings, three arrays

For keys `[2,-1,2,0,-1]`, the interval is -1 through 2. Offset is key minus minimum, evaluated in long before narrowing. Bucket numbers 0, 1, 2, 3 stand for keys -1, 0, 1, 2.

| Bucket key | Frequency | Exclusive start | Destination interval |
| --- | --- | --- | --- |
| -1 | 2 | 0 | `[0,2)` |
| 0 | 1 | 2 | `[2,3)` |
| 1 | 0 | 3 | `[3,3)` |
| 2 | 2 | 3 | `[3,5)` |

A frequency is how many records have the key. An exclusive start counts records with strictly smaller keys. A moving cursor is start plus the number of this key's records already placed. The implementation keeps counts and starts separate; `stableOrder` changes its private cursor array, not the returned histogram from some earlier call.

## Why placement is complete, sorted and stable

Each key owns an interval whose length equals its frequency. Adjacent starts differ by that frequency, so intervals do not overlap and cover exactly n output slots. Before placing an input record, its cursor points to the next unused slot inside its own interval. There cannot be too many placements because the histogram counted exactly these records.

For different keys, all slots of the smaller key come first. For equal keys, the forward scan sees the earlier input index first and assigns it the earlier cursor. That proves sortedness, occurrence preservation and stability. No record disappears and no slot is written twice.

An alternative stores inclusive cumulative counts, the number of keys less than or equal to each key. That value is an exclusive right boundary. It works with a backward input scan and predecrement. Mixing that end cursor with a forward scan reverses equal records. With `[2A,2B]` and end 2, A is placed at 1 and B at 0. The values look sorted while their identities are wrong.

## Runnable Java 17 implementation

Inputs are non-null. Minimum and maximum form an inclusive signed interval. `maxBuckets` is the caller's allocation policy, not a promise that the machine has enough memory. The width is calculated as `(long) maximum - minimum + 1`; widening after int subtraction would be too late. Reversed ranges, nonpositive budgets, oversized intervals and out-of-range keys are rejected. Keys are checked before allocating the histogram. All public sorting results are detached and input arrays are unchanged.

```java
package atlas.sorting;

import java.util.Arrays;
import java.util.Objects;

/** Stable direct addressing over a caller-approved signed key interval. */
public final class CountingPositions {
    private CountingPositions() { }

    /** A detached histogram. The original keys are never changed. */
    public static int[] frequencies(int[] keys, int minimum, int maximum, int maxBuckets) {
        Objects.requireNonNull(keys);
        int width = checkedWidth(minimum, maximum, maxBuckets);
        // Validate first, before a potentially large counter allocation.
        for (int key : keys) checkedOffset(key, minimum, width);
        int[] counts = new int[width];
        for (int key : keys) counts[(int) ((long) key - minimum)]++;
        return counts;
    }

    /** Exclusive starting positions; sum must fit one Java array's length. */
    public static int[] starts(int[] counts) {
        Objects.requireNonNull(counts);
        long sum = 0;
        // A validation pass prevents wrapping either a total or a cursor.
        for (int count : counts) {
            if (count < 0) throw new IllegalArgumentException("negative frequency");
            sum += count;
            if (sum > Integer.MAX_VALUE) throw new IllegalArgumentException("total too large");
        }
        int[] result = new int[counts.length];
        int prefix = 0;
        for (int key = 0; key < counts.length; key++) {
            result[key] = prefix;
            prefix += counts[key];
        }
        return result;
    }

    /** Original input indices in stable ascending-key order. Input is unchanged. */
    public static int[] stableOrder(int[] keys, int minimum, int maximum, int maxBuckets) {
        int[] counts = frequencies(keys, minimum, maximum, maxBuckets);
        int[] next = starts(counts);
        int[] order = new int[keys.length];
        for (int input = 0; input < keys.length; input++) {
            int key = (int) ((long) keys[input] - minimum);
            order[next[key]++] = input;
        }
        return order;
    }

    /** Detached sorted values. Unlike stableOrder, equal primitive values have no identity. */
    public static int[] sorted(int[] keys, int minimum, int maximum, int maxBuckets) {
        int[] order = stableOrder(keys, minimum, maximum, maxBuckets);
        int[] result = new int[keys.length];
        for (int i = 0; i < order.length; i++) result[i] = keys[order[i]];
        return result;
    }

    /** Small immutable teaching trace; cloning accessors do not expose stored arrays. */
    public static final class Trace {
        private final int minimum;
        private final int[] keys, counts, starts, order;
        private Trace(int minimum, int[] keys, int[] counts, int[] starts, int[] order) {
            this.minimum = minimum;
            this.keys = keys.clone();
            this.counts = counts.clone();
            this.starts = starts.clone();
            this.order = order.clone();
        }
        public int minimum() { return minimum; }
        public int[] keys() { return keys.clone(); }
        public int[] counts() { return counts.clone(); }
        public int[] starts() { return starts.clone(); }
        public int[] order() { return order.clone(); }
        public int[] sorted() {
            int[] result = new int[order.length];
            for (int i = 0; i < order.length; i++) result[i] = keys[order[i]];
            return result;
        }
        @Override public String toString() {
            return "counts=" + Arrays.toString(counts) + ", starts=" + Arrays.toString(starts)
                    + ", order=" + Arrays.toString(order) + ", sorted=" + Arrays.toString(sorted());
        }
    }

    public static Trace trace(int[] keys, int minimum, int maximum, int maxBuckets) {
        Objects.requireNonNull(keys);
        int width = checkedWidth(minimum, maximum, maxBuckets);
        if (keys.length > 64 || width > 256) throw new IllegalArgumentException("trace bounds");
        int[] counts = frequencies(keys, minimum, maximum, maxBuckets);
        return new Trace(minimum, keys, counts, starts(counts),
                stableOrder(keys, minimum, maximum, maxBuckets));
    }

    private static int checkedWidth(int minimum, int maximum, int maxBuckets) {
        if (maxBuckets < 1 || maximum < minimum) throw new IllegalArgumentException("range policy");
        long width = (long) maximum - minimum + 1;
        if (width > maxBuckets || width > Integer.MAX_VALUE)
            throw new IllegalArgumentException("range exceeds bucket budget");
        return (int) width;
    }

    private static int checkedOffset(int key, int minimum, int width) {
        long offset = (long) key - minimum;
        if (offset < 0 || offset >= width) throw new IllegalArgumentException("key outside interval");
        return (int) offset;
    }
}
```

## Actual dry run

Scan original indices 0 through 4. Key 2 at index 0 takes output slot 3. Key -1 at 1 takes slot 0. Key 2 at 2 takes slot 4. Key 0 at 3 takes slot 2. Key -1 at 4 takes slot 1. The order array is `[1,4,3,0,2]`. Labels `[A,B,C,D,E]` become `[B,E,D,A,C]`, preserving B before E and A before C.

Run `java -cp 07-sorting-algorithms/target/classes atlas.sorting.CountingPositionsDemo` after the root build. Its actual output is counts `[2,1,0,2]`, starts `[0,2,3,3]`, the order above and values `[-1,-1,0,2,2]`. The [placement ledger](../../worked-examples/counting-destination-ledger.md) follows every cursor.

## Derive time and storage from this API

For a valid interval, histogram initialization costs Theta(R), validation and counting cost Theta(n), prefix construction costs Theta(R), and distribution costs Theta(n). Thus `stableOrder` has Theta(n + R) time and O(n + R) allocated storage including its returned n-index order. Excluding that output, counts and cursors are O(R). `sorted` additionally allocates an n-value output and keeps the intermediate n-index order until it returns, so its auxiliary storage excluding final output is O(n + R), not just O(R). It is not in place.

Even an empty input with a valid large interval allocates counters for that interval. This implementation does not infer a smaller range or silently fall back to a comparison sort. Best and worst valid-input work for a fixed n and R have the same order; sorted input does not bypass counting or prefix scans.

The optional trace repeats bounded passes and keeps detached copies of keys, counts, starts and order. It costs O(n + R) retained storage, with additional copies when accessors are called. It rejects more than 64 input items or 256 buckets. These are teaching limits, not native problem limits. `starts` checks a long running total before constructing int prefixes; negative frequencies and a total above Integer.MAX_VALUE are rejected.

## Boundaries and mistakes

Zero-frequency buckets have empty intervals and share starts with the next nonempty bucket. Duplicates must consume successive slots, not repeatedly overwrite one start. Negative keys are valid after a safe offset; negative array indices are not. A small interval near Integer.MIN_VALUE or Integer.MAX_VALUE works, but the full signed interval has width 4294967296 and is rejected without allocating that range.

Do not call histogram rewriting stable for payload records. Do not confuse a key's frequency with its destination. Do not increment an inclusive maximum to represent an exclusive int bound when that maximum is Integer.MAX_VALUE. Do not assume a supplied bucket budget guarantees allocation success. Null keys are rejected, empty arrays are allowed as an API extension, and singleton arrays still pay for the requested interval.

## Practice, revision and interview checks

[Practice with increasing hints](../../problem-sets/counting-destinations-practice.md) includes Easy 1051 expected-height mismatches, Medium 274 capped citation counts and Hard 41 missing-positive occupancy. The first uses frequency reconstruction without storing a whole expected array. The second needs suffix counts, not a full ordering. The third requires constant auxiliary space, so its final solution uses bounded slot occupancy rather than a separate frequency array. Those distinctions are the point of the [comparison](../../comparisons/counting-sort-and-domain-reduction.md).

Seven new JUnit methods check 87381 four-symbol arrays through length 8 for stable index order, counts, starts and unchanged input. They also check 1000 shifted domains, 100000 values, extreme bounds, detached trace ownership and independent practice oracles. Two clean repository builds pass 1258 tests in 139 suites. Separate exact native functions compile independently and pass 42000 seeded cases plus all eight official examples. These are local checks, not online acceptance.

Before moving on, prove interval disjointness and equal-key order. Explain why O(n + R) can be worse than O(n log n), why only storing values hides instability, why the input scan direction depends on start versus end cursors, and why H-Index does not need exact counts above n. Explain what changes when mutation is forbidden in First Missing Positive. Later mapped source rows remain unfinished.

[Sorting chapter](../README.md) | [Repository root](../../README.md)

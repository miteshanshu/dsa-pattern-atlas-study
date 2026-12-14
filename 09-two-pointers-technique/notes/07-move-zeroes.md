# Move Zeroes, finish the suffix as well as the prefix

## Choose the output contract first

For [0,7,7,7,7], the answer is [7,7,7,7,0]. The array keeps five slots. The four sevens stay four occurrences. They are not deduplicated, sorted or replaced by one representative. The source maps this row to Read-Write Pointers. The reader chooses the next original item. The writer marks where the next nonzero belongs.

I start with the postcondition because the same short loop appears in different problems. [Remove Duplicates](06-remove-duplicates.md) can leave an unspecified physical tail after returning a logical length. Here every suffix slot must be zero. A correct kept prefix is necessary but insufficient. [The earlier array lesson](../../04-arrays/notes/07-move-zeroes.md) has a checked range API. This row develops the pattern-selection proof and exact write tradeoffs with a separate whole-array implementation. It does not replace that earlier code or count a later partition row as complete.

## Prerequisites and ownership

Read [same-direction pointers](02-same-direction-two-pointers.md), [run frontiers](06-remove-duplicates.md) and the [restoration pattern](../../patterns/read-write-restoration.md). [The write ledger](../worked-examples/zero-restoration-write-ledger.md) shows why fewer passes need not mean fewer assignments. [The contract comparison](../comparisons/zero-restoration-versus-stable-partition.md) explains why primitive zero relocation is easier than stable partitioning arbitrary records.

ZeroRestoration accepts any nonnull int array, including empty arrays, negative values, repeated nonzeros and both int extremes. It compares payloads but never adds, subtracts or negates them. Null throws NullPointerException. Its mutators change the caller's existing array. Any alias sees the result. They return an immutable Work value containing the retained count and a long count of executed array-slot assignments. The returned record uses constant space. The copied baseline returns a fresh whole-array result and leaves input alone. Empty copied output is fresh too. It is deliberately not a valid no-copy solution to official 283.

The input is exclusively owned for the duration of a call. There is no concurrent-mutation guarantee or rollback requirement. A zero is a primitive value, not an object with a separate identity. Stability here means the original nonzero subsequence appears unchanged. The code does not preserve the identities of imagined tagged zero records.

## Start with a correct expensive method

Scan from left to right. When the current value is nonzero and earlier zeros leave a gap, save the current value. Shift the processed gap right by one and put the saved value at the gap's first position. Each shift moves a known zero, so the nonzero order survives. This is an adjacent rotation of a zero gap, not a swap with the far tail.

With z initial zeros followed by k nonzeros, each nonzero crosses z slots. The implementation writes z+1 slots per displaced nonzero, so writes total k(z+1). A half-zero, half-nonzero array can force quadratic writes and time. With no gap, the guarded baseline scans without assignments. It still takes linear time to inspect the input. A fresh buffer baseline is linear time but uses n returned slots and is not in place.

## Grow only the committed prefix

At loop entry let read be the next unprocessed position and write the next output position. The original nonzeros in [0, read) appear in order in [0, write). Also 0 <= write <= read <= n. The unread region [read, n) still contains its original values. The processed gap [write, read) is stale scratch, not necessarily zero.

On a zero, advance only read. On a nonzero, save the current value, place it at write and advance write. Advance read in either branch. There cannot be more retained values than processed positions. A destination below read has been consumed; a destination equal to read is the saved current value. No output write reaches beyond read. That is the alias-safety proof, not a claim that the entire suffix is disposable.

![Diagram: Move Zeroes, finish the suffix as well as the prefix](../diagrams/07-move-zeroes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before scan step<br/>write <= read"] --> B["0 through write<br/>Stable kept prefix"]
 B --> C["write through read<br/>Consumed stale slots"]
 C --> D["read through n<br/>Unread original values"]
 D --> E["Save current nonzero<br/>Write only at or behind read"]
 E --> F["After scan ends<br/>Fill complete zero suffix"]
```

</details>

[Editable source](../diagrams/07-move-zeroes.mmd).

The empty prefix establishes the invariant. Skipping or appending maintains it. n-read decreases by one on each scan iteration. When read reaches n, [0, write) contains all original nonzeros in order. Only then fill [write, n) with zero. Earlier filling could destroy an unread nonzero. This second phase establishes the full postcondition. Returning write before it would solve a different problem.

## A stronger zero-gap invariant

The swap alternative keeps [write, read) entirely zero. On a nonzero, if write differs from read, assign the saved nonzero at write and zero at read. Both touched slots are processed or current. The zero gap shifts right and the next retained item is still appended in order. If read equals write, skip the self-swap. At scan termination the gap is already the complete zero suffix, so no fill loop is needed.

This does not justify opposite-end swaps. [0,1,2] can become [2,1,0] by swapping the first zero with the last nonzero. The zero suffix is correct, but the nonzero subsequence is wrong. Direction alone does not define a valid pattern; the region invariant and required ordering do.

## Complete runnable Java

The four mutators below have identical value postconditions. The counters count actual array assignments in these implementations. A saved scalar assignment, comparison, record allocation, array read or JVM operation is outside that metric. The copied result's zero initialization is not compared as an instrumented mutator.

```java
package atlas.twopointers;

import java.util.Objects;

/** Whole-array stable zero relocation. Counters count array assignments, not elapsed time. */
public final class ZeroRestoration {
    private ZeroRestoration() {}

    public record Work(int kept, long writes) {}

    /** A fresh returned array is a baseline, not admissible for official in-place 283. */
    public static int[] copied(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] result = new int[values.length];
        int write = 0;
        for (int value : values) if (value != 0) result[write++] = value;
        return result;
    }

    /** Rotate each nonzero across its preceding processed zero gap. */
    public static Work byShifting(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                if (write != read) {
                    for (int at = read; at > write; at--) {
                        values[at] = values[at - 1];
                        writes++;
                    }
                    values[write] = item;
                    writes++;
                }
                write++;
            }
        }
        return new Work(write, writes);
    }

    /** Exactly n assignments, including self copies and already-zero suffix slots. */
    public static Work copyThenFill(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                values[write++] = item;
                writes++;
            }
        }
        int kept = write;
        while (write < values.length) {
            values[write++] = 0;
            writes++;
        }
        return new Work(kept, writes);
    }

    /** Each destination is considered once; skip assignment if its final value is present. */
    public static Work changedSlotsOnly(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                if (values[write] != item) {
                    values[write] = item;
                    writes++;
                }
                write++;
            }
        }
        for (int at = write; at < values.length; at++) {
            if (values[at] != 0) {
                values[at] = 0;
                writes++;
            }
        }
        return new Work(write, writes);
    }

    /** The processed gap [write,read) is zero, so each displaced nonzero uses two writes. */
    public static Work zeroGapSwaps(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        long writes = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (item != 0) {
                if (write != read) {
                    values[write] = item;
                    values[read] = 0;
                    writes += 2;
                }
                write++;
            }
        }
        return new Work(write, writes);
    }
}
```

Run `mvn -pl 09-two-pointers-technique -am test` from the [root](../../README.md). Run [ZeroRestorationDemo](../src/main/java/atlas/twopointers/ZeroRestorationDemo.java) with `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ZeroRestorationDemo` after the build. Sources and tests do not depend on another repository.

## Dry run and the actual assignment metric

On [0,7,7,7,7], plain copy/fill writes four sevens into slots 0..3 and zero into slot 4: five assignments. Guarded zero-gap swaps displace four nonzeros and use eight assignments. Changed-slots-only writes slot 0 and slot 4: two assignments. Slots 1,2,3 already hold their final values and are skipped. Each gives [7,7,7,7,0], kept 4. A second changed-slots-only call reports zero assignments but still scans the array.

For the guarded overwrite method, each prefix destination is considered once in increasing order. The later zero-fill destinations are disjoint from that prefix. Before its possible write, a destination has never been written by the algorithm. Therefore its current value is its original value. We assign exactly when that value differs from the unique required output. Every algorithm with this output must assign every originally different slot at least once. This method reaches that Hamming-distance lower bound under the specified array-assignment metric. It does not minimize all machine operations or guarantee fastest elapsed time.

## Time, space and boundaries

Copy/fill and changed-slots-only use one n-item scan plus at most n suffix checks. Zero-gap swaps use one n-item scan. Each is Theta(n+1) time and O(1) auxiliary storage, including the Work record. They do not skip the scan on already-correct input. The copy baseline uses O(n) result space. Adjacent shifting is O(n squared) worst case and O(n+1) on arrays without displaced nonzeros. A long write counter avoids overflow in the quadratic count; the maximum Java-array-length quadratic count remains below Long.MAX_VALUE.

All-zero input returns kept 0. All-nonzero input returns kept n. Plain copy/fill still assigns n times in both cases; both guarded linear methods assign zero times. Empty arrays produce Work(0,0). A single zero stays zero. Repeated nonzeros are retained as occurrences, not distinct keys. Input length never changes. Physical suffix correctness is checked in the tests, not merely the prefix.

## Recognition, failure and practice

Use this pattern when a left-to-right predicate emits at most one item and the discarded class has a completely specified replaceable value. If output can expand, forward writing may overtake unread storage. [Duplicate Zeros](../solutions/duplicate-zero-1089.md) reverses direction to construct a truncated expansion. If both arbitrary groups must stay stable, [pivot partition](../solutions/stable-pivot-2161.md) uses a buffer rather than pretending zero-gap swaps are generic. If targets come from payload values instead of a monotone writer, [Hard 41](../../solutions/first-missing-positive-placement-41.md) is a different placement pattern.

The [practice route](../problem-sets/zero-restoration-practice.md) links verified Easy 283/2460 unchanged, adds Easy 1089 and Medium 2161 as labelled contrasts/transfers, and keeps Hard 41 separate. Later source rows remain unfinished. Nine progressive hints explain assumptions before loops. Official problem difficulty does not change to fill a desired tier.

## Revision and interview checks

Why is stale storage safe but unread storage not safe? The invariant names exactly which original values have been consumed. Why does changed-slots-only attain an assignment lower bound? Its destination sets are disjoint and monotone, so equality is checked against an untouched original slot. Why can swaps do more assignments despite one pass? A displaced nonzero can travel through several already-correct final positions. Why is zero relocation not generic stable partition? A primitive zero's identity is irrelevant, but an arbitrary rejected record cannot be recreated by writing a constant. Why is a second scan not automatically quadratic? Total visits add; they are not nested per input item.

[Chapter](../README.md) | [Root](../../README.md)

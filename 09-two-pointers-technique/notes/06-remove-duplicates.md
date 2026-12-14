# Remove duplicates with read and write frontiers

Removing duplicates does not say enough about the answer. I first ask whether one copy survives, two copies may survive, or every repeated value disappears. On [-3,-3,0,2,2,2,7], those rules produce four, six and two retained elements. They are different questions, even though all three can use a reader and a writer.

The PDF maps source 09.06 to Slow-Fast Pointers. Here slow means the output frontier and fast means the input frontier. Neither pointer has a fixed speed. This is not Floyd's one-step/two-step cycle proof. The earlier [Arrays duplicate lesson](../../04-arrays/notes/08-remove-duplicates.md) and [same-direction lesson](02-same-direction-two-pointers.md) remain unchanged. This dedicated lesson adds complete-run selection, delayed commitment, a shifting baseline, the exact memory boundary and linked-node identity transfers. It does not close later source rows.

## Before the loops

Read [arrays](../../04-arrays/README.md), [same-direction pointers](02-same-direction-two-pointers.md) and [complexity](../../02-time-and-space-complexity/README.md). A run is a maximal adjacent group of equal values. On sorted input, every occurrence of one value belongs to the same run. On unsorted [1,2,2,1], removing adjacent repeats leaves [1,2,1], not globally unique [1,2]. That is why this library rejects unsorted input instead of silently offering a different result.

Java arrays do not shrink. A mutator returns a logical length k. Only [0,k) is the answer; the physical suffix still exists and is unspecified. An underscore in an example is explanatory notation, never an int stored in the array. A detached-copy method has a different ownership and space contract.

## A correct slow baseline

Keep a logical size and inspect from index 1. When the current value equals the previous one, shift every later live value left and reduce size. Do not advance the reader after a shift. A new value just arrived in that slot and still needs inspection. [1,1,1,2] exposes the skipped-slot bug.

This preserves a sorted unique prefix one deletion at a time. Every deletion removes one duplicate without reordering retained items. It needs O(1) auxiliary state, but all-equal input forces (n -2)+(n -3)+...+1 shifts, so worst-case time is Theta(n squared). All-distinct input has no shifts and takes Theta(n). It is a useful baseline, not the final in-place method.

## Stop moving the unread suffix

For one-per-run output, read each original value and copy only a new value to write. The processed input may contain many repeats, but the output prefix stays short. For an allowance c, accept a value when write<c or the current value differs from the retained value c slots behind write. The short-circuit guard must come before that indexed access. It also handles the first c accepted items without a separate seed.

Why compare against retained output? Rejected input values must not consume the output allowance. Sorted order makes equal retained values contiguous. If the c-th previous retained value equals the new value, there are already c copies at the end of the output. Otherwise this value has not exhausted its quota. For c=1, this becomes the last-retained comparison. For c=0, return 0 after validating the complete input. A negative allowance is an error.

## When the writer must wait

Only-singleton output cannot accept the first member of a run immediately. A later equal value would invalidate that earlier decision. Save run start and value, move read to the first different value or the end, then accept only when read-start is 1. write never moves ahead of read, so a write cannot damage the next run. The [run-frontier pattern](../patterns/slow-fast-run-frontiers.md) gives the full invariant and standalone template. A linear buffer baseline uses the same selection rule but appends to another array.

![Diagram: Remove duplicates with read and write frontiers](../diagrams/06-remove-duplicates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
 A["Sorted input: -3,-3,0,2,2,2,7"]
 A --> B["Keep one: -3,0,2,7"]
 A --> C["Keep two: -3,-3,0,2,2,7"]
 A --> D["Singletons: 0,7"]
```

</details>

[Editable source](../diagrams/06-remove-duplicates.mmd).

## Detailed dry run

For [-3,-3,0,2,2,2,7], begin read 0/write 0. Close [-3,-3] at read 2, length 2, reject and leave write 0. Close [0] at read 3, length 1, copy 0 to index 0, then write 1. Close [2,2,2] at read 6, length 3, reject. Close [7] at read 7, length 1, copy 7 to index 1, then write 2. Return 2. The live answer is [0,7], regardless of stale values after index 1.

At the boundary before each run, [0,write) contains exactly the accepted original runs before read. [write,read) is consumed scratch. [read,n) is unread and must remain intact. During run discovery, read advances but no write occurs. Once the run closes, its decision is final. The [worked ledger](../worked-examples/run-retention-ledger.md) also traces a quota rejection and its effect on write.

## Complete Java 17 implementation

```java
package atlas.twopointers;

import java.util.Arrays;
import java.util.Objects;

/** Sorted whole arrays. Mutators return a logical length; the tail is unspecified. */
public final class RunDeduplication {
    private RunDeduplication() {}

    private static void sorted(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i - 1] > values[i])
                throw new IllegalArgumentException("input must be nondecreasing");
    }

    /** Correct quadratic baseline: recheck the slot whose suffix just shifted. */
    public static int oneByShifting(int[] values) {
        sorted(values);
        int size = values.length, read = 1;
        while (read < size) {
            if (values[read] != values[read - 1]) read++;
            else {
                for (int at = read + 1; at < size; at++) values[at - 1] = values[at];
                size--;
            }
        }
        return size;
    }

    /** One representative per sorted run. Zero values is an ordinary empty result. */
    public static int onePerRun(int[] values) {
        return atMost(values, 1);
    }

    /** Compare against retained output, not overwritten input history. */
    public static int atMost(int[] values, int allowance) {
        Objects.requireNonNull(values, "values");
        if (allowance < 0) throw new IllegalArgumentException("negative allowance");
        sorted(values); // Validate all input before any write, even when allowance is zero.
        if (allowance == 0) return 0;
        int write = 0;
        for (int read = 0; read < values.length; read++) {
            int item = values[read];
            if (write < allowance || item != values[write - allowance])
                values[write++] = item;
        }
        return write;
    }

    /** Remove every member of a repeated run, keeping only original frequency-one values. */
    public static int singletonRuns(int[] values) {
        sorted(values);
        int write = 0, read = 0;
        while (read < values.length) {
            int start = read, item = values[read];
            while (read < values.length && values[read] == item) read++;
            if (read - start == 1) values[write++] = item;
        }
        return write;
    }

    /** Linear buffer baseline for singleton runs. Input stays unchanged; result is detached. */
    public static int[] singletonCopy(int[] values) {
        sorted(values);
        int[] result = new int[values.length];
        int size = 0, read = 0;
        while (read < values.length) {
            int start = read, item = values[read];
            while (read < values.length && values[read] == item) read++;
            if (read - start == 1) result[size++] = item;
        }
        return Arrays.copyOf(result, size);
    }
}
```

## Contracts and costs

Every method rejects null. Every method checks nondecreasing order before mutating anything. atMost rejects negative allowances, including on an empty array. Zero allowance still checks sorted order. Empty input returns 0 or an empty detached result. Full int values, including both extremes, are ordinary data. Equality and ordering comparisons need no arithmetic on the values, so no sentinel or subtraction is needed. Concurrent caller mutation is outside this contract.

The two frontier scans each take O(n) time and O(1) auxiliary state. The validation pass adds another O(n), not another asymptotic factor. Both frontiers only move forward; nested run loops still inspect each item a bounded number of times. All-distinct, all-equal and empty-result nonempty input are linear here because validation and reading still happen. The early zero-allowance result is linear on a nonempty valid input too. singletonCopy takes O(n) time, O(n) temporary/output storage and returns a fresh exact-length array. oneByShifting has quadratic worst-case time as derived above.

## Run and inspect the logical answer

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.RunDeduplicationDemo
```

```text
Original [-3, -3, 0, 2, 2, 2, 7]
One per run [-3, 0, 2, 7]
At most two [-3, -3, 0, 2, 2, 7]
Singleton runs [0, 7]
Detached singleton copy [0, 7]
Original unchanged [-3, -3, 0, 2, 2, 2, 7]
```

## Recognition and common mistakes

Sorted input plus a stable retained prefix suggests read/write compaction. A keep-at-most rule needs retained-output quota. A keep-only-if-frequency-one rule needs run closure. Unsorted global membership needs a set or another counting method. A contiguous minimum window needs movable range state, not output compaction. The [comparison](../comparisons/run-quota-versus-singleton-selection.md) makes those choices explicit.

Do not treat every position from write onward as scratch. Only consumed storage before read can be overwritten safely. Do not seed from values [0] without handling empty input. Do not count kept positions in the physical suffix. Do not compare c slots behind read when rejected values should not count. Do not claim O(1) extra space for the detached-copy baseline. Do not sort a caller's array unless changing its order is permitted.

## Practice and revision

[Verified practice](../problem-sets/run-deduplication-practice.md) separates direct Easy 26/Medium 80 array reuse from new Easy 83/Medium 82 linked-node transfers. Hard 76 is a window-state contrast, not a Hard duplicate-removal problem. The native implementations do not add this library's validation to judge-guaranteed input.

Why is a repeated value one run? Nondecreasing order prevents it from returning after a larger value. Why can write trail read? Rejected items create space, while accepted output never exceeds processed input. Why wait for run closure? A first occurrence alone cannot establish original frequency one. What does k mean? A count and exclusive prefix end, not the last valid index. Can the output equal the whole input? Yes. All-distinct one-per-run output has k=n, so it is a prefix, not necessarily a strict prefix.

For revision, trace a long repeated run, a final singleton, allowance 0 and a repeated run at the head of a linked list. Then explain why the two list variants retain different objects. [83](../solutions/keep-one-83.md) keeps the first object of each run; [82](../solutions/singletons-82.md) keeps only objects from original singleton runs.

[Chapter](../README.md) | [Repository](../../README.md)

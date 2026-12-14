# Read-Write Restoration, commit then finish the tail

## Central idea and recognition

A reader examines original input left to right. A writer appends accepted values to a stable output prefix. Once input is exhausted, a separate restoration step establishes the required physical tail. Move Zeroes is the concrete example: keep nonzeros, then zero every remaining slot. This is source 09.07's Read-Write Pointers mapping, not a substitute for every other same-direction pattern.

Recognition clues are caller-owned array storage, a subsequence that must stay ordered, a predicate deciding whether an item stays, and output no longer than processed input. The postcondition must say what happens after the kept prefix. If it says nothing, the shorter logical-prefix template is sufficient. If it requires zero, this restoration template supplies the missing step.

## Preconditions and proof

The Java template accepts a nonnull whole int array. Empty input is allowed. All nonzeros, including int extremes, are ordinary kept values. Zero is the only discarded primitive value. It returns the count of nonzeros and mutates the existing array. No sortedness is required and no payload arithmetic is used. This is not a generic user-supplied predicate API with callback purity or exception guarantees.

At scan entry, [0, write) is the original accepted subsequence of [0, read), and [read, n) is unread input. The invariant write <= read protects unread storage. Save the current value before writing. Skipping zero keeps the prefix; appending a nonzero extends it in order. Since read always advances, the scan terminates. Afterward every original nonzero is committed. Only then does zero-fill restore [write, n). The returned boundary stays the nonzero count even while a separate loop variable fills the suffix.

![Diagram: Read-Write Restoration, commit then finish the tail](diagrams/read-write-restoration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["read 0,write 0"] --> B{"Unread input?"}
 B -->|yes| C{"Nonzero?"}
 C -->|yes| D["Append<br/>write++"]
 C -->|no| E["Skip"]
 D --> F["read++"]
 E --> F
 F --> B
 B -->|no| G["Zero suffix<br/>Return kept count"]
```

</details>

[Editable source](diagrams/read-write-restoration.mmd).

## Template implementation, complete independent class

```java
package atlas.patterns;

import java.util.Objects;

/** Exact zero-restoration template; not a generic stable partition of tagged records. */
public final class ReadWriteRestoration {
    private ReadWriteRestoration() {}

    public static int restore(int[] values) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        for (int read = 0; read < values.length; read++) {
            int current = values[read];
            if (current != 0) values[write++] = current;
        }
        for (int at = write; at < values.length; at++) values[at] = 0;
        return write;
    }
}
```

The file is [ReadWriteRestoration.java](templates/ReadWriteRestoration.java). It is compiled separately in the checkpoint tests and compared with an independent buffer oracle. This plain template deliberately performs exactly n array assignments, including self-copies. The course implementation's guarded variants make different assignment tradeoffs without changing the proof's protected unread region.

## Worked example and dry run

For [0,-4,0,9], read 0 skips zero, write 0. read 1 saves -4, writes destination 0, then write 1. read 2 skips zero. read 3 saves 9, writes destination 1, then write 2. The physical array before fill is [-4,9,0,9]. That suffix is not yet an answer. Filling slots 2 and 3 yields [-4,9,0,0], return 2. The original nonzero sequence [-4,9] is preserved. A negative value is not discarded merely because it is below zero.

## Costs, variants and failure

One full scan plus at most one suffix scan is Theta(n+1) time, O(1) auxiliary space. A buffer baseline needs n result slots. Adjacent shifting is quadratic when many nonzeros cross long zero gaps. A zero-gap swap variant uses a stronger gap invariant and needs no fill. A changed-slot-only variant compares each destination with its required value and can attain the minimum number of array assignments. None of these facts proves fastest elapsed time or minimum total machine operations.

Do not clear unread storage. Do not increment write on zero. Do not stop after the prefix when the full suffix is specified. Do not confuse nonzero occurrences with distinct nonzeros. Do not erase arbitrary rejected objects by filling a constant. Expansion with more outputs than input needs another safe direction; [1089](../09-two-pointers-technique/solutions/duplicate-zero-1089.md) constructs from the right. Stable multi-class output may use a buffer; [2161](../09-two-pointers-technique/solutions/stable-pivot-2161.md) preserves both less/greater orders.

## Practice and related patterns

Direct Easy 283 and sequential-transform Easy 2460 are linked unchanged in the [practice route](../09-two-pointers-technique/problem-sets/zero-restoration-practice.md). Easy 1089 is a reverse-expansion contrast, Medium 2161 a stable-buffer transfer, and Hard 41 a value-derived-placement contrast. The last is not strict read/write compaction. [Read/write pointers](read-write-pointers.md), [run frontiers](../09-two-pointers-technique/notes/06-remove-duplicates.md) and [the main note](../09-two-pointers-technique/notes/07-move-zeroes.md) explain adjacent contracts. Why can the writer not overtake the reader? Why is the gap stale rather than zero? Which operation restores the final postcondition? Answer those before memorizing the loop.

[Atlas](../README.md)

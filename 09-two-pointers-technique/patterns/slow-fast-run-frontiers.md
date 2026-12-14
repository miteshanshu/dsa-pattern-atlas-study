# Slow-fast run frontiers and delayed commitment

The reader discovers a complete group. The writer commits only groups that satisfy a rule whose answer is now final. This is useful when the first member alone does not tell me whether the group survives. Sorted singleton filtering is the concrete example. The original PDF calls the source technique Slow-Fast Pointers; here the useful distinction is discovery versus committed output, not fixed travel speeds.

## Recognition and preconditions

Look for ordered equal groups, stable output, an in-place prefix and a decision that depends on run length. The whole array must be nondecreasing for global singleton selection. A run-based filter on unsorted input would only know adjacent groups. Input must be writable and no other thread may change it during validation or scanning. A stream could buffer a candidate run value and length, but this array template promises a logical prefix in the same storage.

## Exact invariant

At the outer-loop boundary, 0<=write<=read<=n. Prefix [0,write) is the correct stable output for original input [0,read). No accepted value from that processed region is missing or duplicated. Input [read,n) is unchanged. Consumed [write,read) may contain stale values and is irrelevant.

Save start=read and item=values [read]. The inner loop advances read across exactly this run without writing. At closure, [start,read) is nonempty and maximal, and read-start is its original length. If it is 1, write the saved item. Before writing, write<=start<read, so the destination cannot overlap unread input. Otherwise leave write alone. This restores the outer invariant.

read increases at least once per run, so the loop terminates. At read=n, every original run has been classified. The invariant then proves that [0,write) is the full result in original order. There is no need to clear the suffix.

![Diagram: Slow-fast run frontiers and delayed commitment](../diagrams/slow-fast-run-frontiers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["write <= read; unread input intact"] --> B["Save start and item"]
 B --> C["Close equal run; read reaches next run"]
 C --> D{"Run length one?"}
 D -->|yes| E["Write item; write++"]
 D -->|no| F["Reject run"]
 E --> G["Continue from read"]
 F --> G
```

</details>

[Editable source](../diagrams/slow-fast-run-frontiers.mmd).

## Template implementation, standalone Java 17

This class is separate from the library and can compile on its own with Java 17. It validates before any writes.

```java
import java.util.Objects;

/** Standalone Java17 template. Only original frequency-one runs survive. */
public final class SortedRunFrontier {
    private SortedRunFrontier() {}
    public static int retainSingletons(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++)
            if (values[i - 1] > values[i]) throw new IllegalArgumentException("not sorted");
        int read = 0, write = 0;
        while (read < values.length) {
            int start = read, item = values[read];
            while (read < values.length && values[read] == item) read++;
            if (read == start + 1) values[write++] = item;
        }
        return write;
    }
}
```

## Worked example and baseline choice

For [1,1,2,3,3,4], run [0,2) is repeated, so reject it. Run [2,3) is singleton 2 and writes index 0. Run [3,5) is repeated, so reject it. Run [5,6) is singleton 4 and writes index 1. read ends 6 and write ends 2. The retained prefix is [2,4]. Values in the old suffix are not output.

A buffer baseline appends accepted run values into a second array and trims it. That gives the same O(n) scan with O(n) allocation. If the question keeps one copy instead, repeated deletion and shifting is a correct O(n squared) baseline, while comparing each value with the last retained value is the linear compaction rule. Those are alternative policies, not successive stages of the singleton algorithm.

## Variants and failure conditions

To keep groups of original length at most t, wait for closure and then copy the allowed original group or a representative, according to the specified output. State that contract before changing code. To cap each value at c copies, closure is unnecessary; the retained-output quota test is simpler. To keep exactly one globally on unsorted input, a set does not establish original frequency one. Count frequencies first or use a different contract.

Do not confuse slow-fast with Floyd. Floyd asks whether repeated next transitions meet in a cycle, not which prefix cells are committed. A sliding window maintains a candidate interval and may remove items from its left boundary. This writer never retracts a committed singleton because it waits for certainty before committing.

## Cost and interview checks

Each item is visited once for validation and once for run discovery. The outer loop does not rescan closed runs, so time is O(n), not O(n squared). Saved indices, a value and the writer take O(1) auxiliary space. All int values are safe because values are compared directly and never used as sentinels. Empty input returns 0 without dereferencing index 0.

Can I overwrite [write,n)? No. Only [write,read) is consumed scratch at a boundary. Why store item? It is the stable run value while reading, and makes the later write independent of overwritten processed cells. Why not eagerly write then undo? Undoing a duplicate decision complicates ownership and can accidentally keep a repeated run. Waiting makes the proof local.

Practise [Easy 83](../solutions/keep-one-83.md) for one representative and [Medium 82](../solutions/singletons-82.md) for delayed linked-run rejection. Compare [quota and exact-frequency output](../comparisons/run-quota-versus-singleton-selection.md), then inspect the [worked ledger](../worked-examples/run-retention-ledger.md).

[Chapter](../README.md) | [Repository](../../README.md)

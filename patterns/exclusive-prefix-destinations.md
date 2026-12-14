# Exclusive Prefix Destinations

![Diagram: exclusive-prefix-destinations](../07-sorting-algorithms/diagrams/exclusive-prefix-destinations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Counts by key: 2, 1, 0, 2"] --> B["Prefix before each key: 0, 2, 3, 3"]
 B --> C["Intervals: [0,2), [2,3), [3,3), [3,5)"]
 C --> D["Forward scan: earlier equal input arrives first"]
 D --> E["Write its original index at next[key]"]
 E --> F["Advance only that key cursor"]
 F --> G["Every slot filled once; earlier equal record stays first"]
```

</details>

Prefix sums can turn group sizes into disjoint storage addresses. This pattern appears when each item has a known group and the output must put all records of smaller groups before all records of larger groups. In counting sort the group is the key offset. The idea also fits stable partitioning into several categories or packing grouped records into a flat array.

## Preconditions and the boundary meaning

The input is a nonnegative count per group. The sum fits the output index type and the output has that many slots. For group k, start[k] is the total count of groups strictly smaller than k. Its interval is start[k] through start[k]+count[k], excluding the right endpoint. A zero count gives an empty interval, not a missing group.

Before each prefix step, prefix equals the sum of all earlier counts. Store it as the current group's start, then add that group's count. The final prefix is the output length. This is an exclusive scan. A cumulative count including the current group has a different meaning and cannot be substituted without changing placement direction and updates.

## Template implementation

This exact method from the [complete library](../07-sorting-algorithms/src/main/java/atlas/sorting/CountingPositions.java) performs a separate long-total validation pass before the int construction pass.

```java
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
```

For `[2,1,0,2]`, prefix begins at 0. Store 0, then add 2. Store 2, then add 1. Store 3, then add 0. Store 3, then add 2. Starts are `[0,2,3,3]` and total is 5. The intervals are `[0,2)`, `[2,3)`, `[3,3)` and `[3,5)`.

## Stable distribution template

Clone or privately own the starts as moving cursors. Scan original records from left to right. Each record takes its key's next slot, then that cursor advances. The exact library method below first obtains counts and starts, then places original indices rather than discarding payload identity.

```java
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
```

## Why no two records collide

Different groups own nonoverlapping intervals because each start is exactly the preceding endpoint. Within one group, every write advances its cursor. The number of writes is exactly that group's count, so the cursor neither escapes its interval nor leaves a hole. Those facts prove that all original indices occur once. Smaller-group intervals precede larger-group intervals, proving key order. Earlier equal-key input indices get earlier cursor values, proving stability.

For the [five-record ledger](../worked-examples/counting-destination-ledger.md), index 0 with key 2 takes slot 3 before index 2 with key 2 takes slot 4. Index 1 with key -1 takes slot 0 before index 4 takes slot 1. No comparison between those records is needed during placement.

## A similar-looking variant with a different scan direction

Inclusive cumulative counts represent exclusive right boundaries. To fill from those ends, scan input from right to left and write at `--end[key]`. The later equal record then takes the later output slot. Scanning forward with the same decrement reverses ties. Using `end[key]--` instead accesses one past the group's right endpoint on its first write.

For `[2A,2B]`, end is 2. Backward scan puts B at 1, A at 0. Forward scan puts A at 1, B at 0. A primitive-key test sees `[2,2]` either way, so tests must retain original indices or labeled records. Our test oracle orders indices by key and then original index independently of counting.

## Cost, variants and failure conditions

Building starts costs Theta(R) time and O(R) output. Distribution adds Theta(n) time and O(n) index output. The complete stable order uses O(n + R) storage, not constant space. It is not an in-place cycle permutation. Parallel placement needs per-partition offsets or synchronization; unsynchronized increments of a shared cursor do not preserve this sequential proof.

The helper rejects negative counts and totals above Integer.MAX_VALUE. It accepts a total exactly equal to that bound as a numeric prefix contract; this does not promise that an actual output array of that length can be allocated. Cursor meaning must be kept distinct from a frequency after placement. If later code still needs the original starts, keep a separate copy as the bounded trace does.

Practice [Height Checker](../solutions/height-mismatch-1051.md) to see when destination materialization can be skipped. Practice [H-Index](../solutions/capped-citations-274.md) for suffix rather than prefix counts. Neither needs a stable output permutation. Revise by proving disjointness, completeness and tie order separately. The [main lesson](../07-sorting-algorithms/notes/07-counting-sort.md) explains the full signed-range contract and alternatives.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

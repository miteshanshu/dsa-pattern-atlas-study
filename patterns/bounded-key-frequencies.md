# Bounded-Key Frequency Counting

![Diagram: bounded-key-frequencies](../07-sorting-algorithms/diagrams/bounded-key-frequencies.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Known signed interval: -1 through 2"] --> B["Compute width 4 in long; check caller budget"]
 B --> C["Validate every key before counter allocation"]
 C --> D["Allocate one counter per possible key"]
 D --> E["For 2, -1, 2, 0, -1 increment offsets"]
 E --> F["Final counts: 2, 1, 0, 2"]
 F --> G["Counts preserve multiplicity, not record order"]
```

</details>

A bounded-key histogram stores one count for every possible key. Recognition starts with the domain, not with a word like sort. If the key interval is small enough to address directly, a counter array can replace repeated membership scans or hash lookups. The input may be unsorted and may contain duplicates.

## Preconditions and invariant

Keys must map safely to a dense interval of R slots, and allocating and scanning those slots must be acceptable. After reading any prefix, counter k equals the number of already-read records whose offset is k. Incrementing the current key changes exactly the corresponding count. Induction over the input proves the full histogram. The sum of all counters equals n.

For signed keys, subtract a minimum in long. The interval width must also be computed in long. The implementation validates every input key before allocating its counter array, then makes a second pass to count. A caller can therefore reject a bad key without first reserving a large valid interval. This is still O(n + R), with an extra linear validation pass.

## Template implementation

The exact method from [CountingPositions](../07-sorting-algorithms/src/main/java/atlas/sorting/CountingPositions.java) calls the library's checked range and offset helpers. Compile it as part of that complete class, not as a standalone fragment.

```java
    public static int[] frequencies(int[] keys, int minimum, int maximum, int maxBuckets) {
        Objects.requireNonNull(keys);
        int width = checkedWidth(minimum, maximum, maxBuckets);
        // Validate first, before a potentially large counter allocation.
        for (int key : keys) checkedOffset(key, minimum, width);
        int[] counts = new int[width];
        for (int key : keys) counts[(int) ((long) key - minimum)]++;
        return counts;
    }
```

`checkedWidth` rejects reversed ranges and a width beyond `maxBuckets` or Integer.MAX_VALUE. `checkedOffset` rejects keys below minimum or beyond the last slot. The bound is inclusive, so minimum equal to maximum needs one slot. It does not need `maximum + 1` in int arithmetic.

## Work through an example

For `[2,-1,2,0,-1]` over -1 through 2, begin with `[0,0,0,0]`. Read 2 to obtain `[0,0,0,1]`. Read -1 to obtain `[1,0,0,1]`. Read the second 2 to obtain `[1,0,0,2]`. Read 0 for `[1,1,0,2]`, then -1 for `[2,1,0,2]`. Bucket 2, which represents key 1, remains zero.

That histogram can reconstruct the sorted primitive values by repeating each key its count times. It cannot reconstruct which equal-key record came first. The [prefix destination pattern](exclusive-prefix-destinations.md) supplies stable record destinations when identity matters. A histogram by itself loses all original positional information.

## Baselines, costs and variants

Scanning the input once for each possible key costs O(nR). Incrementing the addressed counter counts every record once. Array initialization and later full-domain scans cost O(R), so total work is Theta(n + R) and counter storage is O(R). Even for zero records, allocating this implementation's requested interval costs O(R).

A HashMap stores only encountered keys, useful when distinct count d is tiny but range R is enormous. Expected counting work can be O(n), but sorted traversal still needs ordering those d keys or another ordered structure. Replacing the array with a map does not magically retain the same dense-scan cost model. Coordinate compression sorts distinct keys first and trades direct range dependence for O(n log n) preprocessing in a comparison-based implementation.

Capping keys is valid only if the requested answer cannot distinguish the capped values. In [H-Index](../solutions/capped-citations-274.md), h is at most n, so citations n and n+100 have identical effect on every candidate. Capping ordinary sorting keys at n would destroy their order. A boolean occupancy array is enough for presence, but is wrong for multiplicities needed by [Height Checker](../solutions/height-mismatch-1051.md).

## Failures and revision

A range near the full int domain is not suitable even if there are only two keys. Do not index by the raw negative key. Do not allocate a wide array and hope an exception will serve as normal control flow. This API rejects a budget violation explicitly and makes no memory-availability guarantee within the budget. Null input and bad bounds are rejected; duplicate keys and empty input are valid.

Use the [practice set](../problem-sets/counting-destinations-practice.md) to decide whether frequency, suffix count, occupancy or stable distribution is actually needed. Explain why incrementing a counter preserves the prefix invariant, why the count sum cannot exceed this input array's int length, and why a returned histogram must not share internal mutable state with a retained trace. Compare with [full sorting](../comparisons/counting-sort-and-domain-reduction.md) before choosing direct addressing.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

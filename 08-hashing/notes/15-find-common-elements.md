# Find common elements

[Hashing](../README.md) | [Repository](../../README.md)

I first decide what common means. If 4 occurs three times in one array and twice in the other, a set intersection returns 4 once. A multiset intersection returns it twice. This source row maps HashSet Intersection, so the main contract is unique common values, not matching positions or repeated pairs.

## Recognition and preconditions

Use set intersection when the question asks which values belong to both collections and repetition does not add meaning. There is no sorted-input requirement. Values need a stable equality rule. For this library they are Java int values, so negative numbers and both integer extremes work without special sentinels.

Read [HashSet basics](02-hashset-basics.md), [frequency counting](03-frequency-counting.md) and [duplicate detection](04-find-duplicates.md). The two input arrays are read-only. Empty arrays are valid. A null reference is rejected rather than silently treated as empty. Every returned array is detached and contains each answer once.

Set membership is symmetric, but an array has an order. The baseline preserves the first array's first-occurrence order. The hash method stores the shorter array and follows first occurrences in the scanned array. On equal lengths it stores the first and scans the second. The sorted-copy method returns increasing order. These are different valid representations of the same mathematical intersection, not interchangeable order guarantees.

## Visual explanation

![Diagram: 15 find common elements](../diagrams/15-find-common-elements.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Store shorter input<br/>9,4,2,4 becomes set 9,4,2"] --> B["Scan longer input<br/>9,4,7,9,1"]
 B --> C["remove 9 succeeds<br/>emit 9; remaining 4,2"]
 C --> D["remove 4 succeeds<br/>emit 4; remaining 2"]
 D --> E["7 absent; repeated 9 absent<br/>1 absent"]
 E --> F["Unique intersection 9,4<br/>inputs unchanged"]
```

</details>

[Editable source](../diagrams/15-find-common-elements.mmd).

## Baseline, search and reject duplicates

For each value in the first array, check whether it is already in the output. If so, skip it. Otherwise scan the second array until a match is found. Append only if both membership and uniqueness hold.

Correctness follows directly from those checks. Every emitted value came from the first array and was found in the second. An emitted value cannot be emitted again because it is now in the output. Every common value eventually reaches its first eligible occurrence in the first array and is appended.

Let n and m be the input lengths and k the number of distinct common values. Membership scans cost at most O(nm), and checking earlier output costs at most O(nk). The total is O(nm + nk + n), including the outer scan. Since k <= min(n, m), this is quadratic in the usual equal-size case. Working variables are constant-sized, but the mutable output and final returned copy use O(k) storage. An empty second array still leaves an O(n) outer scan.

## HashSet intersection by removal

Build a fresh set from the shorter input, then scan the longer input. If removing the scanned value succeeds, append it. A successful removal means two things at once: the value belonged to the stored input, and it has not been emitted before.

The invariant is that the set contains exactly the distinct stored values that have not matched an earlier scanned element. Initially none has matched. A failed removal changes nothing. A successful removal deletes one newly matched value and emits it once. At the end, every value present in both inputs has been encountered and emitted. Values in only one side cannot pass both conditions.

Destructive removal is safe here because the set was created inside the method. It does not remove elements from either input array. Do not apply this reasoning to a caller-owned mutable set without copying it first.

## Exact Java implementation

The three approaches below are alternatives. The [compiled class](../src/main/java/atlas/hashing/CommonElements.java) and [demo](../src/main/java/atlas/hashing/CommonElementsDemo.java) are separate from this note.

```java
package atlas.hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Unique integer intersections. Inputs are not modified; null references are rejected. */
public final class CommonElements {
    private CommonElements() { }

    /** Baseline: preserve first-array order by scanning both membership and prior output. */
    public static int[] byNestedScan(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        List<Integer> result = new ArrayList<>();
        for (int value : first) {
            boolean already = false;
            for (int seen : result) if (seen == value) { already = true; break; }
            if (already) continue;
            for (int other : second) if (other == value) { result.add(value); break; }
        }
        return array(result);
    }

    /** Hash the shorter input; emit each match at its first occurrence in the scanned input. */
    public static int[] byHashRemoval(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[] stored = first.length <= second.length ? first : second;
        int[] scanned = first.length <= second.length ? second : first;
        Set<Integer> remaining = new HashSet<>();
        for (int value : stored) remaining.add(value);
        List<Integer> result = new ArrayList<>();
        for (int value : scanned) if (remaining.remove(value)) result.add(value);
        return array(result);
    }

    /** Sort detached copies, then compare without subtraction to handle extreme values. */
    public static int[] bySortedCopies(int[] first, int[] second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[] a = first.clone(), b = second.clone();
        Arrays.sort(a); Arrays.sort(b);
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) i++;
            else if (a[i] > b[j]) j++;
            else {
                int value = a[i]; result.add(value);
                while (i < a.length && a[i] == value) i++;
                while (j < b.length && b[j] == value) j++;
            }
        }
        return array(result);
    }

    private static int[] array(List<Integer> values) {
        int[] out = new int[values.size()];
        for (int i = 0; i < out.length; i++) out[i] = values.get(i);
        return out;
    }
}
```

## Dry run and output order

Take first [9,4,7,9,1] and second [9,4,2,4]. The shorter second array becomes set {9,4,2}. Scanning the first array removes 9, then 4. The next 7 is absent. The repeated 9 no longer exists in the set. The final 1 is absent. Output is [9,4]. The unmatched 2 stays in the local set and is discarded with the method.

| Scanned value | Removal | Remaining membership | Output |
| --- | --- | --- | --- |
| 9 | success | 4,2 | 9 |
| 4 | success | 2 | 9,4 |
| 7 | absent | 2 | 9,4 |
| 9 | already removed | 2 | 9,4 |
| 1 | absent | 2 | 9,4 |

The demo prints [9,4], [9,4] and [4,9] for baseline, hash removal and sorted copies. The hash output is not produced by iterating HashSet, so it has a defined scan order even though HashSet iteration order is unspecified. Exchanging the input arguments can change that output order while preserving membership.

## Complexity and tradeoffs

The hash method inserts at most min(n, m) distinct values and probes each scanned element once. Under the HashSet API's proper hash-dispersion assumption, expected time is O(n+m). It is not an unconditional worst-case guarantee. Auxiliary lookup storage is O(min(n, m)), with O(k) output. The ArrayList and returned primitive array coexist during conversion, which is another O(k), not zero extra output storage.

Sorting detached copies takes O(n log n + m log m) time plus an O(n+m) merge. Copy storage is O(n+m), in addition to output and the sorting implementation's workspace. If inputs are already sorted and may be read directly, a two-pointer intersection can avoid those copies. That is a different precondition, not a free improvement to this read-only unsorted contract. Compare values with < and >, not subtraction that can overflow. Skip all equal runs after an emitted match.

If the caller already has two HashSets, iterating the smaller and probing the larger avoids rebuilding both. But Java HashSet iteration depends on size plus backing capacity. A heavily depleted or oversized set is not guaranteed to iterate in time proportional only to its current size. Our integer algorithm scans arrays instead. The [capacity comparison](../comparisons/intersection-order-and-capacity.md) separates these models.

## When the similar pattern fails

A set loses multiplicity. For [4,4,4] and [4,4], the unique result is [4], not [4,4]. Use remaining frequency counts for the repeated-match contract. A union uses membership in either collection, not both. A join may need index pairs and can produce many more results than a set intersection.

For intersection across several arrays, candidates must survive every array. Duplicates within one array must not count as appearances in several arrays. A per-array set or per-array duplicate guard keeps that invariant. The [rolling-candidate comparison](../comparisons/rolling-common-candidates.md) explains the update, without silently assuming each array has unique values.

Native Medium 2657 counts common values of growing permutation prefixes. Its incremental two-probe update relies on each value appearing once per input. Native Hard 2306 transforms ideas into first-letter buckets of suffixes, then uses intersection sizes to remove invalid swaps. Neither transformation is justified merely because a problem title contains common or intersection.

## Edge cases and common mistakes

Check an empty side, no overlap, one shared value repeated many times, all values shared, swapped lengths, equal lengths, negative values and integer extremes. Do not sort the original arrays, subtract int values in a comparator, emit on contains without removing or tracking an emitted set, promise sorted hash output, or use Arrays.asList(int[]) as if it produced a collection of boxed integers.

Java retainAll mutates its receiver and returns whether it changed, not the intersection itself. Copy the receiver when its ownership is not yours. A list argument can make repeated contains checks linear. The [ownership comparison](../comparisons/set-and-multiset-intersection.md) explains these differences.

## Practice, revision and interview questions

Follow the [practice route](../problem-sets/common-elements-practice.md). Easy 349 returns unique common values. Medium 2657 maintains the size of a growing intersection. Hard 2306 counts pairs after subtracting suffix overlap. Official statements and Java starters were checked; local tests are not online verdicts or a personal solve claim.

Explain why successful removal proves both membership and uniqueness. State which input controls output order. Why can swapping inputs change array order but not set equality? Why is retaining only the smaller side enough? Why does a count map answer a different question? What happens if a prefix input repeats a value? When does HashSet iteration cost include more than its current size?

Compare the [hash-removal template](../patterns/consume-common-membership.md), [candidate intersection](../comparisons/rolling-common-candidates.md), [worked ledger](../worked-examples/common-membership-ledger.md), [set versus multiset](../comparisons/set-and-multiset-intersection.md) and [order/capacity tradeoffs](../comparisons/intersection-order-and-capacity.md). Later hash collisions, rolling hash and custom keys remain their own unfinished source rows.

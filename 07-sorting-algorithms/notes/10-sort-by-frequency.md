# Sort by Frequency

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## Count values before deciding their order

A value's rank can depend on how often it appears, not on how large it is. In `[4,2,4,7,2,4,9]`, the counts are `4:3`, `2:2`, `7:1`, `9:1`. If I want common values first, 4 comes before 2. The question still has not told me whether 7 or 9 comes first. Frequency direction and tie policy are separate parts of the contract.

The PDF maps this row to **HashMap + Custom Comparator**. I count each key, freeze one record per distinct key, sort those records and expand each count. Sorting all occurrences repeats comparisons between copies that have identical rank. Sorting only distinct groups avoids that repeated work when there are many duplicates.

Read [counting sort](07-counting-sort.md) for frequency tables, [merge sort](04-merge-sort.md) for comparison sorting, and [the frequency ledger](../worked-examples/frequency-order-ledger.md) for the full state change. This row uses tie-breaking, but does not complete the later Sort by Multiple Conditions row.

![Diagram: Count groups, order them, expand counts](../diagrams/10-sort-by-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 4, 2, 4, 7, 2, 4, 9"] --> B["Count each key<br/>4:3, 2:2, 7:1, 9:1"]
 B --> C["Freeze groups with first index<br/>Counts stop changing"]
 C --> D["Sort count descending<br/>Tie: first appearance"]
 D --> E["Groups: 4, 2, 7, 9<br/>Counts: 3, 2, 1, 1"]
 E --> F["Expand complete groups<br/>4, 4, 4, 2, 2, 7, 9"]
```

</details>

## Start with a direct reference

For each position, scan the earlier prefix to see whether its value was already handled. For a new value, scan the full input to count it. Insert its group into an already ranked list by shifting later groups. Finally emit each group's value its counted number of times.

This does not need hashing. The prefix checks and repeated counting take O(n²) time in the worst case. Inserting u distinct groups takes O(u²), which is covered by O(n²) because u <= n. The groups need O(u) auxiliary space and the returned array O(n). The [library](../src/main/java/atlas/sorting/FrequencyOrdering.java) keeps this method as `quadratic`, including the same explicit tie choices as the faster method. It is a small-input reference, not a suitable large-input default.

## Freeze a sortable summary

Scan left to right. A map entry stores `(value,count,firstIndex)`. A repeated value increments count and keeps the original first index. After processing the first i items, the map describes exactly that prefix. This is the counting invariant.

Once counting finishes, copy map values to a list of immutable groups. No count changes during the sort. The comparator first compares counts in the requested direction. If those tie, it compares values ascending, values descending, or first indices ascending. The first-index policy deliberately groups a key by its first appearance, rather than depending on map iteration order.

HashMap does not promise iteration order. A stable sorting algorithm cannot restore first appearance after an unordered map has already discarded that order. Store the first index explicitly. Grouping also changes the meaning of stability: grouping all equal keys is not the same as preserving every original occurrence among equal-frequency keys. For `[2,1,2,1]`, first-appearance grouping gives `[2,2,1,1]`, not the interleaved original input.

The comparator uses `Integer.compare`, never `a.value()-b.value()`. Subtracting MIN_VALUE from MAX_VALUE can overflow and reverse an ordering decision. Reversing a whole composed comparator reverses tie order too. The implementation switches only the frequency comparison, then applies the unchanged chosen tie rule.

## Why expansion is correct

The counting pass creates one group for each distinct value and counts every occurrence once. Sorting changes group order, not group contents. The comparator gives a deterministic lexicographic order over the relevant fields. During expansion, the emitted prefix contains exactly all copies of earlier ranked groups. Appending all copies of the next group preserves both the multiset and the required group ordering. The final array therefore has the original length and multiset, with contiguous equal values and the requested frequency/tie order.

For first-appearance ties, distinct actual groups have different first indices. The public comparator also compares values if fabricated groups reuse the same first index. A comparator can consider two fabricated records equivalent even if other record fields differ. Do not reuse it as a TreeSet identity rule without deciding whether that equality matches the collection's purpose.

## Java implementation

The full class below is also compiled from the linked source file. `sorted` returns a new array without changing the input. `measured` returns immutable groups and a defensive copy of the output; its comparison count records actual comparator calls, not elapsed time or hash probes. Null arrays or options are rejected, including for empty arrays.

```java
package atlas.sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Count first, freeze each distinct key, sort groups, then expand. */
public final class FrequencyOrdering {
    private FrequencyOrdering() { }
    public enum Direction { INCREASING, DECREASING }
    public enum Tie { VALUE_ASCENDING, VALUE_DESCENDING, FIRST_APPEARANCE }
    public record Group(int value, int count, int firstIndex) { }

    public static int[] sorted(int[] values, Direction direction, Tie tie) {
        return measured(values, direction, tie).values();
    }

    public static Result measured(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        Comparator<Group> order = comparator(direction, tie);
        Map<Integer, Group> counts = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Group old = counts.get(values[i]);
            counts.put(values[i], old == null ? new Group(values[i], 1, i)
                    : new Group(old.value(), old.count() + 1, old.firstIndex()));
        }
        List<Group> groups = new ArrayList<>(counts.values());
        long[] comparisons = {0};
        groups.sort((a, b) -> { comparisons[0]++; return order.compare(a, b); });
        int[] result = new int[values.length];
        int next = 0;
        for (Group group : groups)
            for (int i = 0; i < group.count(); i++) result[next++] = group.value();
        return new Result(result, groups, comparisons[0]);
    }

    /** Comparator fields never change while sorting. No key subtraction or global reversal. */
    public static Comparator<Group> comparator(Direction direction, Tie tie) {
        Objects.requireNonNull(direction, "direction");
        Objects.requireNonNull(tie, "tie");
        return (a, b) -> {
            int frequency = direction == Direction.INCREASING
                    ? Integer.compare(a.count(), b.count()) : Integer.compare(b.count(), a.count());
            if (frequency != 0) return frequency;
            return switch (tie) {
                case VALUE_ASCENDING -> Integer.compare(a.value(), b.value());
                case VALUE_DESCENDING -> Integer.compare(b.value(), a.value());
                // Value fallback makes this public comparator deterministic even on fabricated groups.
                case FIRST_APPEARANCE -> {
                    int position = Integer.compare(a.firstIndex(), b.firstIndex());
                    yield position != 0 ? position : Integer.compare(a.value(), b.value());
                }
            };
        };
    }

    public record Result(int[] values, List<Group> groups, long comparisons) {
        public Result {
            values = values.clone();
            groups = List.copyOf(groups);
        }
        @Override public int[] values() { return values.clone(); }
    }

    /** Readable quadratic reference: recount each new value and insertion-sort distinct groups. */
    public static int[] quadratic(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        Comparator<Group> order = comparator(direction, tie);
        List<Group> groups = new ArrayList<>();
        for (int i = 0; i < values.length; i++) {
            boolean seen = false;
            for (int j = 0; j < i; j++) if (values[j] == values[i]) { seen = true; break; }
            if (seen) continue;
            int count = 0;
            for (int value : values) if (value == values[i]) count++;
            Group group = new Group(values[i], count, i);
            int insertion = groups.size();
            groups.add(group);
            while (insertion > 0 && order.compare(groups.get(insertion - 1), group) > 0) {
                groups.set(insertion, groups.get(insertion - 1));
                insertion--;
            }
            groups.set(insertion, group);
        }
        int[] result = new int[values.length];
        int next = 0;
        for (Group group : groups)
            for (int i = 0; i < group.count(); i++) result[next++] = group.value();
        return result;
    }

    /** At most64input items; snapshots are groups after counting and after sorting, not each compare. */
    public static Trace trace(int[] values, Direction direction, Tie tie) {
        Objects.requireNonNull(values, "values");
        if (values.length > 64) throw new IllegalArgumentException("trace limit is 64 values");
        Result result = measured(values, direction, tie);
        List<Group> firstSeen = new ArrayList<>(result.groups());
        firstSeen.sort(Comparator.comparingInt(Group::firstIndex));
        return new Trace(firstSeen, result.groups());
    }
    public record Trace(List<Group> countedInFirstAppearanceOrder, List<Group> ranked) {
        public Trace {
            countedInFirstAppearanceOrder = List.copyOf(countedInFirstAppearanceOrder);
            ranked = List.copyOf(ranked);
        }
    }
}
```

## Dry run: common values first, first appearance for ties

Counting `[4,2,4,7,2,4,9]` leaves `(4,3,0)`, `(2,2,1)`, `(7,1,3)`, `(9,1,6)`. Sort count descending and first index ascending. The group order remains 4,2,7,9. Expand 4 three times, 2 twice, then 7 and 9 once: `[4,4,4,2,2,7,9]`.

If the tie rule changes to value descending, the final two groups reverse: `[4,4,4,2,2,9,7]`. If frequency changes to increasing while first appearance stays fixed, the result is `[7,9,2,2,4,4,4]`. The [worked ledger](../worked-examples/frequency-order-ledger.md) shows each update and the separate expansion invariant.

## Complexity comes from n items and u groups

Counting takes expected O(n) time under the map's normal dispersion assumption. A default-sized map grows with the number of entries; its entry iteration costs capacity plus size, O(u) here. Sorting u immutable groups takes O(u log u), then expansion writes n output items. Total expected time is O(n + u log u), not automatically O(n log n), and not guaranteed O(n) just because a map is involved.

Auxiliary map/list/sort space is O(u), plus O(n) returned output. Immutable records are replaced during counting, so there can be O(n) total record allocations over the run, although live retained summary space is O(u). Defensive result-array copies add linear work and output-sized memory but do not change these bounds. With all keys equal, u=1 and counting/output dominate. With all keys distinct, u=n and sorting can dominate. A highly oversized preallocated map would also make iteration cost depend on that capacity.

`trace` accepts at most 64 items and stores only the counted and ranked group lists, not every counting prefix or comparison. Its retained snapshots are O(u), unlike a trace that copies every growing map. Building the trace currently calls measured sorting, so temporary output arrays still make peak construction space O(n+u). Only the retained trace lists are O(u). The cap makes classroom output readable, not asymptotically cheaper.

## Recognition and alternatives

Use this transformation when output order is based on a frequency that can be computed before sorting. Ask whether the task wants all occurrences, only distinct keys, top k keys, or a dynamic sequence of pushes/pops. Those outputs need different reconstruction and data structures.

The [dedicated pattern](../../patterns/count-freeze-sort-expand.md) gives a reusable template. The [comparison](../comparisons/frequency-order-contracts.md) separates per-occurrence sorting, distinct sorting, frequency buckets, heaps and dynamic ranking. A frequency bucket is indexed by count, not by the numeric value ranges from bucket sort. A bounded alphabet can use a count array instead of hashing. A top-k heap can avoid sorting every group, but a full output still requires a policy for all groups. Do not mutate a count map used by an existing priority-queue comparator and expect the heap to repair itself.

## Edge cases and mistakes

An empty array returns an empty independent array. One key produces one group. All unique keys make the tie rule the entire order. Negative and extreme integer values are ordinary keys, so no range-sized array is allocated. Counts fit int because there cannot be more occurrences than array positions. First indices also fit int. An input array too large for available memory can still fail allocation; the algorithm does not promise unlimited storage.

A frequency-only comparator may leave tied keys in arbitrary map order and may interleave occurrences if applied to a heap of all items. Comparing boxed Integer counts with `==` can compare object identities rather than counts; use numeric comparisons. A character solution over Java `char` is not automatically a Unicode code-point or grapheme solution. The native text exercise here contains only ASCII letters and digits.

## Practice and increasing hints

[The practice set](../problem-sets/frequency-order-practice.md) contains verified Easy, Medium and Hard problems with separate original solutions and whole runnable classes. 1636 fixes a decreasing-value tie after increasing frequency. 451 permits any tie order but requires equal characters together. 895 is a dynamic extension, with recency rather than numeric value resolving ties. Its heap stores immutable occurrence priorities rather than one live mutable key.

## Questions I should be able to answer

Why sort u groups rather than n occurrences? Why does a stable sort of HashMap entries not establish first-appearance order? What exactly does first-appearance grouping preserve? Which part of a comparator changes when frequency direction reverses? Why can an integer subtraction violate transitivity? When would a count array, frequency buckets or a top-k heap be preferable? Why does a changing map not update an existing heap's ordering?

## Revision and related material

Count each key, freeze the complete rank, order groups with explicit ties, then expand the requested representation. State n and u separately. Preserve input ownership, avoid subtraction, and distinguish static ranking from dynamic priority.

Sources: Java 17 HashMap, Comparator, PriorityQueue. Source ledger. Also see [counting sort](07-counting-sort.md), [radix sort](08-radix-sort.md), and [bucket sort](09-bucket-sort.md). Their ordering criteria differ even when they begin by counting.

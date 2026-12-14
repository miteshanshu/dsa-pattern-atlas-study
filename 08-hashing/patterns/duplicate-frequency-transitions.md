# Frequency transitions for duplicate reports

[Main note](../notes/04-find-duplicates.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

A frequency map keeps more information than a membership set. For duplicate reporting, the useful event is often the transition 1 to 2. The states 2, 3 and 4 all mean "repeated", but only the first transition should append a distinct repeated value.

Use this pattern when the problem asks both which values repeat and how often, or when counts will support later updates. A missing key means zero. Each arrival increments one key. With no removals, the count reaches 2 exactly once. This is the reason the append test is==2 rather than>1.

![Diagram: Only the count transition to two creates a distinct report](../diagrams/duplicate-frequency-transitions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count 0<br/>Not seen"] --> B["Read 5: count 1<br/>Do not report"]
 B --> C["Read 5: count 2<br/>Append 5 once"]
 C --> D["Read 5: count 3<br/>Update count; no append"]
 D --> E["Final report<br/>Value 5 has 3 copies"]
```

</details>

The exact implementation is [distinctRepeatedByCounts](../src/main/java/atlas/hashing/FindDuplicates.java). It reads the old count, stores old+1, and appends only if the new value is 2. The library's repeatedCounts instead waits until the scan ends and filters final counts. That second method uses LinkedHashMap to define first-arrival order.

For [8, 3, 3, 8], the count transitions emit [3, 8]. The final map is ordered 8:2 then 3:2. The final-filter report is therefore [8:2, 3:2]. Neither order is wrong. Quietly substituting one for the other is wrong.

The prefix-count invariant proves correctness by induction: initially all counts are zero; the arriving key is the only multiplicity that changes. Expected scan time is O(n), and map state is O(d). If I sort the filtered keys, that adds O(r log r). General hash iteration does not itself promise sorted or insertion order.

For this finite int [] scan, int counts are bounded by the input length. An indefinite stream needs long counters or explicit overflow checks. If counts can decrease,==2 can happen repeatedly. An active duplicate set must add on 1 to 2 and remove on 2 to 1. A lifetime report might intentionally retain a key forever. Those are different contracts.

A count map is not automatically the best answer to a constant-space problem. In 442 the values 1 through ncan encode visited state in the input itself. In 220 exact-key counts do not answer a range query when valueDiff>0. Those failures help recognise when a familiar map is retaining the wrong information.

Practice: [217](../solutions/duplicate-217.md), [442](../solutions/duplicates-442.md), [220](../solutions/duplicate-range-220.md). Compare [seen and reported sets](duplicate-seen-and-reported.md) when only membership and unique duplicate output are needed.

## Template implementation

This method is copied directly from the runnable library,with its imports and class in the linked source.

```java
    public static List<Integer> distinctRepeatedByCounts(int[] values) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Integer> counts = new HashMap<>();
        List<Integer> answer = new ArrayList<>();
        for (int value : values) {
            int next = counts.getOrDefault(value, 0) + 1;
            counts.put(value, next);
            if (next == 2) answer.add(value);
        }
        return List.copyOf(answer);
    }
```

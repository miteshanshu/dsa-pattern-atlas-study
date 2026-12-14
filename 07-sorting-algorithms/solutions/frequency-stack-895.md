# Maximum Frequency Stack

[Official statement](https://leetcode.com/problems/maximum-frequency-stack/) | [Main note](../notes/10-sort-by-frequency.md) | [Chapter](../README.md)

Native difficulty: Hard. Original local implementation, no online submission claim.

## Static ordering stops being enough

Each pop removes the most frequent remaining value. If counts tie, remove the occurrence closest to the current stack top. A static sorted list of values becomes outdated after operations. A heap whose comparator reads a changing count map also becomes invalid: changing the map does not sift old heap entries into new positions.

The implementation stores one immutable occurrence per push: `(value,frequencyReached,time)`. A push increments the value's live count and records that new count with a strictly increasing sequence time. The heap prefers larger frequencyReached, then later time. A pop removes the best occurrence and decrements its value's live count. Remove zero counts from the map. The records' comparison fields never change.

![Diagram: Immutable occurrence priorities](../diagrams/frequency-stack-895.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push: 5, 7, 5, 7, 4, 5"] --> B["Highest immutable level<br/>5 at level 3, time 5"]
 B --> C["Pop 5, now tied level 2<br/>7 time 3 beats 5 time 2"]
 C --> D["Pop 7, then 5 at level 2"]
 D --> E["All remaining level 1<br/>4 time 4 is most recent"]
 E --> F["Pop 4<br/>Older lower-level records remain useful"]
```

</details>

## Why older records are not stale garbage

For each value, surviving occurrence records have levels 1 through its current count. Higher levels for the same value outrank lower ones, so a pop cannot remove an older level before its newer higher level. After the highest level is removed, the next lower level is exactly the value's new live count. A later repush creates a new top level with a newer timestamp. This invariant holds initially, after a push, and after a pop.

Therefore the largest frequency level anywhere is the largest live count. At that level, each candidate record is its value's most recent remaining occurrence, so choosing the latest time gives the required recency tie. Buried lower levels are needed later, not arbitrary outdated map snapshots. No lazy stale-entry test is needed for this representation.

The native limit is 20000 total calls, so a long timestamp cannot wrap. This class does not claim to support more than Long.MAX_VALUE pushes without another timestamp policy. Pop on empty throws NoSuchElementException as a defensive extension; the native statement guarantees nonempty pop.

## Dry run with changing ties

Push 5,7,5,7,4,5. Their immutable `(value,level,time)`records are`(5,1,0)`,`(7,1,1)`,`(5,2,2)`,`(7,2,3)`,`(4,1,4)`,`(5,3,5)`. Pop removes 5  at level  3. Then 7  at level  2  wins recency over  5  at level  2. Then 5  at level  2 wins. All remaining levels are 1, so 4  at time  4 wins. Returned values are 5,7,5,4, matching the official operation sequence.

## Alternatives and cost

A direct reference keeps the entire current push history, recounts all values, scans from the end for a maximum-count value and removes that occurrence. A simple quadratic recount reference is useful for small randomized histories but expensive per pop. A map plus frequency-indexed stacks can achieve expected O(1) amortized operations by exploiting this particular contract; that specialized alternative is not the ordinary PriorityQueue below.

This heap has s records for s remaining pushes. Heap push/pop costs O(log(s+1)), plus expected O(1) map work, with O(s+u) live storage. A heap can retain an array capacity from a larger past size; allocated storage can therefore depend on the maximum prior concurrent size, not just the current number of records. Iterator order is not priority order. Only poll/remove head extracts the selected item.

## Checks and failure cases

The 1 official sequence and 6000 seeded 70 operation histories are checked against independent live-history selection, then fully drained. Tests cover a value disappearing/reappearing, ties after pops, repeated same values, separate objects and the 20000 call boundary with 0 and 1000000000. A mutable map comparator is not an acceptable substitute. Sorting all past pushes by their current value count also loses the level invariant and can select the wrong historical occurrence.

## Hints and related material

Count and recency are separate fields. Freeze both on each push. Keep old lower levels because they become current after higher levels are removed. [Contract comparison](../comparisons/frequency-order-contracts.md) explains why this is a dynamic extension of frequency ranking, not an extra completed source row. [Practice](../problem-sets/frequency-order-practice.md) has staged hints.

## Runnable native class

```java
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
class FreqStack {
    private record Occurrence(int value, int frequency, long time) { }
    private final Map<Integer, Integer> counts = new HashMap<>();
    private final PriorityQueue<Occurrence> heap = new PriorityQueue<>((a, b) -> {
        int frequency = Integer.compare(b.frequency(), a.frequency());
        return frequency != 0 ? frequency : Long.compare(b.time(), a.time());
    });
    private long nextTime;
    public FreqStack() { }
    public void push(int val) {
        int frequency = counts.getOrDefault(val, 0) + 1;
        counts.put(val, frequency);
        heap.offer(new Occurrence(val, frequency, nextTime++));
    }
    public int pop() {
        if (heap.isEmpty()) throw new NoSuchElementException("empty frequency stack");
        Occurrence latest = heap.remove();
        int remaining = counts.get(latest.value()) - 1;
        if (remaining == 0) counts.remove(latest.value());
        else counts.put(latest.value(), remaining);
        return latest.value();
    }
}
```

The [standalone source](../judge/frequency-stack-895/FreqStack.java) and compiled adapter have the same method bodies.

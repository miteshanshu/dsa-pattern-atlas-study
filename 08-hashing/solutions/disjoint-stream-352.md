# Disjoint stream intervals merge at neighbors

[Hashing](../README.md) | [Main note](../notes/10-longest-consecutive-sequence.md) | [Repository](../../README.md)

![Diagram: Disjoint stream intervals merge at neighbors](../diagrams/disjoint-stream-352.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current intervals: [1, 1], [3, 3], [7, 7]"] --> B["Add 2: touches left and right<br/>Bridge into [1, 3]"]
 B --> C["Current: [1, 3], [7, 7]"]
 C --> D["Add 6: touches right only<br/>Replace key 7 with key 6"]
 D --> E["Snapshot: [1, 3], [6, 7]<br/>Rows are detached copies"]
```

</details>

[LeetCode 352](https://leetcode.com/problems/data-stream-as-disjoint-intervals/) is a stateful data structure. Each addNum updates the seen-value set, and getIntervals returns sorted maximal intervals for all values seen so far. Duplicate arrivals do not change the represented set.

The official universe is 0..10000, with at most 30000 total calls and at most 100 output queries. A Boolean array plus a full universe scan is a simple baseline: mark on insertion, then collect each maximal true run when queried. Addition is O(1), a query costs O(U+r), and retained space is O(U), where U=10001 and r is output interval count. This is also the independent test oracle.

## Keep just the current components

The optimized representation is a TreeMap from interval start to interval end. The invariant is sorted, nonempty, pairwise disjoint intervals with no two intervals adjacent. Their union is exactly the inserted values. Maximality is necessary: `[1,2]` and `[3,4]` must be represented as `[1,4]`, not as two neighboring rows.

Find the interval with greatest start at most value using floorEntry. If its end already covers value, return without changes. Otherwise find the least start at least value using ceilingEntry. Because coverage was excluded, that right start, if any, is strictly larger. Only these two neighboring intervals can touch the new singleton.

There are four remaining cases. If neither touches, insert `[value,value]`. If only left touches, extend its end to value. If only right touches, remove its old start and insert a new interval beginning at value with the old end. If both touch, extend the left interval through the right end and remove the right start. Long arithmetic is used for the adjacency comparisons so their meaning is explicit, even though the official bounded domain is already safe.

## Trace the official sequence

Start empty. Adding 1 creates `[1,1]`. Adding 3 creates `[3,3]`. Adding 7 creates `[7,7]`. Adding 2 touches the left end 1 and right start 3, so the two intervals become `[1,3]`. Adding 6 touches the right interval starting 7, so its key changes from 7 to 6 and its end stays 7. The snapshot is `[[1,3],[6,7]]`.

Adding 2 again is already covered by `[1,3]` and changes nothing. If 5 then 4 arrive,5 first extends the right component to `[5,7]`;4 then bridges `[1,3]` and `[5,7]` into `[1,7]`. These intermediate states distinguish right extension from bridging both sides.

## Why local merging is complete

Before insertion the intervals satisfy the invariant. If value is covered, the union and maximality are unchanged. Otherwise the only newly added point is value itself. An interval farther left than the floor interval has a strict gap before that floor interval and cannot newly reach value. An interval farther right than the ceiling interval is similarly separated. Only the nearest two intervals can be adjacent to the singleton.

Merging exactly the touching neighbors therefore adds value and nothing else, preserves sorted nonoverlap and removes every new adjacency. Untouched intervals keep their invariant. Induction from the empty constructor proves the representation after every update, including bridges and duplicates.

```java
import java.util.Map;
import java.util.TreeMap;

class SummaryRanges {
    private final TreeMap<Integer,Integer> intervals = new TreeMap<>();

    public SummaryRanges() {}

    public void addNum(int value) {
        if (value < 0 || value > 10_000) throw new IllegalArgumentException("value outside official domain");
        Map.Entry<Integer,Integer> left = intervals.floorEntry(value);
        if (left != null && left.getValue() >= value) return;
        Map.Entry<Integer,Integer> right = intervals.ceilingEntry(value);
        boolean joinsLeft = left != null && (long) left.getValue() + 1 == value;
        boolean joinsRight = right != null && (long) value + 1 == right.getKey();
        if (joinsLeft && joinsRight) {
            intervals.put(left.getKey(), right.getValue());
            intervals.remove(right.getKey());
        } else if (joinsLeft) {
            intervals.put(left.getKey(), value);
        } else if (joinsRight) {
            intervals.remove(right.getKey());
            intervals.put(value, right.getValue());
        } else {
            intervals.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] result = new int[intervals.size()][2];
        int i = 0;
        for (Map.Entry<Integer,Integer> interval : intervals.entrySet()) {
            result[i][0] = interval.getKey();
            result[i++][1] = interval.getValue();
        }
        return result;
    }
}
```

The [Maven adapter](../src/main/java/atlas/hashing/nativeadapters/DisjointStream352.java) renames the class and constructor together and adds its package. Method bodies remain the same. The judge-native file keeps the official SummaryRanges class, public no-argument constructor, void addNum(int) and int[][] getIntervals() shapes.

## Output ownership, costs and boundaries

getIntervals allocates a new outer array and new two-element rows on every call. Editing an earlier returned row cannot alter the map. Sharing retained row arrays would violate that contract even if the outer array were new. The map stores Integer endpoints rather than caller-owned mutable row arrays.

With r current intervals, insertion uses a fixed number of TreeMap searches and updates, taking O(log(r+1)) time. Retained state is O(r). An output query traverses r entries and returns r rows, so it costs O(r) time and returned space. That output cost cannot be described as logarithmic merely because lookup uses a tree. The implementation is sequential, not a concurrent stream collector.

The local API enforces the official domain and rejects values outside 0..10000. It accepts duplicates and handles both endpoints 0 and 10000. Empty state returns an empty array. No interval-count limit smaller than the possible universe is imposed. The current official call limit is a caller constraint, not a counter silently enforced by the object.

Tests compare every output after 3000 seeded insertions with a Boolean-universe scan, test bridge/left/right/isolated/duplicate cases and mutate returned snapshots before continuing. Native standalone execution independently checks 40000 stream states. No online acceptance is claimed. This practice does not complete a later interval source row. See the [practice route](../problem-sets/consecutive-sequence-practice.md) and [batch versus online comparison](../comparisons/consecutive-values-counts-and-streams.md).

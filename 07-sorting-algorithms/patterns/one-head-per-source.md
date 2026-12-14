# Min heap over one head per source

[Sorting chapter](../README.md) · [Repository root](../../README.md)

## Central idea

The heap stores eligible next choices, not every remaining value. For a sorted source, its first unconsumed value stands in for the entire remaining suffix. The minimum among those representatives is the next globally safe output.

## Recognition clues and preconditions

Look for several ordered sequences, a request for sorted output or a smallest prefix, and a cheap way to advance one sequence. Array rows expose a next index. Linked lists expose next pointers. Pair-sum rows can expose the next column without materialising all pairs.

Every source must already be ordered by the same key used by the queue. Sources must be known before output, or an arrival rule must guarantee that a later source cannot contain an earlier value. A single bounded-displacement array has a different eligibility proof.

## Why it works

Every unseen occurrence belongs to a source. Its first unconsumed occurrence is no larger. The minimum representative is therefore no larger than any unseen occurrence. After emitting it, replace just that representative. This restores the invariant and consumes one occurrence.

![Diagram: one-head-per-source](../diagrams/one-head-per-source.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each active source contributes<br/>its first unconsumed value"] --> B["Every hidden value is at least<br/>its own source head"]
 B --> C["Minimum head is globally safe<br/>Emit exactly that occurrence"]
 C --> D["Advance only the winning source<br/>Restore one head per active source"]
 D --> E["Every removal consumes one value<br/>N removals finish the merge"]
```

</details>

## Template implementation

The complete [library](../src/main/java/atlas/sorting/SortedSources.java) validates rows before seeding. Its immutable `Occurrence(value,row,column)` gives a route to the successor. The following is the actual heap method from that library.

```java
    public static int[] heapMerge(int[][] rows) {
        int[] result = new int[checkedLength(rows)];
        PriorityQueue<Occurrence> heads = seed(rows);
        int write = 0;
        while (!heads.isEmpty()) {
            Occurrence next = heads.remove();
            result[write++] = next.value();
            advance(rows, heads, next);
        }
        return result;
    }
```

## Worked example and dry run

A=[1,4], B=[1,3], C=[] starts with A0=1 and B0=1. A0 wins by row order, so the next frontier is B0=1,A1=4. Then B0 wins and exposes B1=3. Emitting 3 exhausts B. Finally emit 4. Output is [1,1,3,4]. A second 1 is not a duplicate to discard.

## Complexity and memory

For k supplied rows, r nonempty rows and N values, checked merging is O(k+N log(1+r)). Queue storage is O(r), and the returned array is O(N). Initial repeated offers are included. An empty-heavy outer array makes the O(k) term necessary. The trace sorts candidate copies for display and retains prefixes; it does not inherit the fast method's bound.

## Variants

A prefix merge can stop after q outputs, reducing post-seeding heap work to O(q log(1+r)). Initial repeated offers still cost O(r log(1+r)), and full eager input validation costs O(k+N). An indexed priority queue can update a source's key. A standard Java queue can remove a head and offer a fresh immutable record instead. Both need the same frontier proof. A callback can avoid retained output but changes ownership and error behavior.

## Common mistakes and failure conditions

`PriorityQueue.iterator()` is not pop order. Mutating a queued key breaks heap order. Subtracting signed values in a comparator can overflow. Forgetting a row coordinate loses the successor. Treating equal values as one loses occurrences. An unsorted row hides a smaller value and invalidates the proof.

## Alternatives and practice

[Balanced merge rounds](../../comparisons/frontier-heap-vs-merge-rounds.md) fit materialised arrays. [K-way cursors](k-way-merge-cursors.md) explain source ownership independently of the heap. [Practice 88/373/23](../problem-sets/multiway-practice.md) separates backward two-way merging, implicit pair rows and linked-list successors.

## Revision questions

What bounds the queue? At most one head per nonempty source. Why is removing a head safe? Its row suffix cannot contain a smaller value. What gives stable origin order? The declared value/row/column comparator, not the queue alone.

# Merge k Sorted Lists without changing input links

[Sorting chapter](../07-sorting-algorithms/README.md) · [Repository root](../README.md)

[Official Hard 23](https://leetcode.com/problems/merge-k-sorted-lists/). Each source list is sorted. Empty outer input and null heads are valid. This solution creates fresh output nodes. It does not reuse or edit input nodes.

![Diagram: multiway-list-copy-23](../07-sorting-algorithms/diagrams/multiway-list-copy-23.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Source heads 1, 1, 2<br/>Each node stands for its sorted suffix"] --> B["Remove the minimum source head<br/>Copy its value into a fresh result node"]
 B --> C["Offer only that node's successor<br/>Never edit an input next pointer"]
 C --> D["Continue until all sources end<br/>Output 1, 1, 2, 3, 4, 4, 5, 6"]
 D --> E["New result nodes own their links<br/>Original lists remain unchanged"]
```

</details>

## Reasoning and preconditions

A current node is the smallest remaining node in its sorted list. Keep one current node per nonempty source. Remove the smallest, copy its value to the result tail, and expose its next node. The input lists must be finite, acyclic and sorted. The native method trusts those properties instead of scanning for violations.

The queue entry also stores the source index. Equal node values prefer the earlier source. Because only one node from a source is queued at a time, its internal order follows naturally. Comparator helpers avoid signed-int subtraction.

## Why copying matters

Relinking can save result-node allocation when source nodes are disjoint and disposable. This implementation instead preserves every original next pointer. Even shared acyclic tails can be read once per logical source without corrupting links. Their values appear once per source occurrence. Cycles still do not terminate and remain invalid. This ownership choice spends O(N) new nodes and must be stated rather than calling the whole solution O(k) space.

## Native Java

```java
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    private record Head(ListNode node, int source) { }
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Head> heads = new PriorityQueue<>(Comparator.comparingInt((Head h) -> h.node().val)
                .thenComparingInt(Head::source));
        for (int r = 0; r < lists.length; r++) if (lists[r] != null) heads.offer(new Head(lists[r], r));
        ListNode dummy = new ListNode(), tail = dummy;
        while (!heads.isEmpty()) {
            Head next = heads.remove();
            tail.next = new ListNode(next.node().val); tail = tail.next;
            if (next.node().next != null) heads.offer(new Head(next.node().next, next.source()));
        }
        return dummy.next;
    }
}
```

LeetCode supplies ListNode, so the standalone class does not redeclare it. [Standalone class](../07-sorting-algorithms/judge/multiway-23/Solution.java). [Maven adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/multiway23/Solution.java) uses a local public ListNode fixture and otherwise keeps the algorithm unchanged.

## Dry run

Sources [1,4,5],[1,3,4],[2,6] seed heads 1 from source 0,1 from source 1 and 2 from source 2. Copy source 0's1 and offer its 4. Copy source 1's1 and offer its 3. Copy source 2's2 and offer its 6. Continue with 3,4 from source 0,4 from source 1,5,6. Result [1,1,2,3,4,4,5,6]. All input links still point to their original successors.

## Correctness and termination

Every live queue entry is a first unconsumed node. Its source suffix cannot hide a smaller value. The queue minimum is globally safe, and copying it preserves the already sorted prefix. Offering only its successor restores the frontier invariant. Finite acyclic sources contain N logical occurrences, so N removals finish. Copying creates no output cycle because each appended node is new and starts with null next.

## Complexity

Let k be the number of source slots, r the non-null heads, and N the total source-node occurrences. Inspecting heads costs O(k). Heap operations cost O(N log(1+r)). Live frontier storage is O(r), and the returned list has O(N) new nodes. Inputs are not included as auxiliary storage. Repeated offers during seeding are covered by the same bound.

## Boundaries and mistakes

Empty lists return null. One nonempty list is copied rather than returned directly. Duplicate values remain. Negative values need no special case. Do not offer null. Do not accidentally return dummy rather than dummy.next. Do not claim input preservation after using tail.next=removedNode; that is a different relinking algorithm. Do not add the same successor from multiple directions inside one source.

## Checks and related work

[MultiwayNativeTest](../07-sorting-algorithms/src/test/java/atlas/sorting/MultiwayNativeTest.java) checks 8000 seeded sets against a sorted value oracle, verifies every original next reference, rejects output/input identity overlap, and checks two logical sources sharing the same finite list. [The worked ledger](../worked-examples/merge-sources-ledger.md) uses array coordinates for the same successor rule. [Practice hints](../07-sorting-algorithms/problem-sets/multiway-practice.md) link the three difficulty levels.

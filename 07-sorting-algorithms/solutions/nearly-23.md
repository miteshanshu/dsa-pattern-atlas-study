# 23 Merge k Sorted Lists, one head per sorted run

[Official problem](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | [Practice](../problem-sets/nearly-sorted-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## A later node cannot beat its own head

The statement allows 0..10000 lists, each length at most 500, with at most 10000 nodes in total and values -10000..10000. Every list is ascending. The implementation assumes separate acyclic list nodes and reuses them. It changes next links, not values or entries in the supplied heads array. Shared tails or cycles are outside this contract and could break the frontier invariant.

![Diagram: nearly-23](../diagrams/nearly-23.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted lists: 1 4 5; 1 3 4; 2 6<br/>Initial heads: 1, 1, 2"] --> B["Remove one minimum head<br/>Save its following node"]
 B --> C["Link the original node to output<br/>Admit only its following node"]
 C --> D["Repeat with current run heads<br/>Every original node emitted once"]
 D --> E["Result: 1, 1, 2, 3, 4, 4, 5, 6<br/>Existing next links are changed"]
```

</details>

A direct reference scans every current head for the least, costing O(N·r+r) for N nodes and r lists. A min heap keeps only one current head per nonempty list. Every later node in that list is at least its head, so the global minimum is among heap heads. Remove it, save its following pointer, link it to the output, and admit that following node. The output prefix stays sorted and contains exactly the emitted original nodes.

For `[1, 4, 5]`, `[1, 3, 4]`, `[2, 6]`, the first candidates are 1, 1, 2. Emitting a 1 admits its list's next node, not a neighbor from another list. Repeating yields `[1, 1, 2, 3, 4, 4, 5, 6]`. Equal heads may be returned in either identity order because PriorityQueue ties are arbitrary. This solution does not promise stable identity across lists.

## Ownership and costs

The saved following pointer keeps traversal separate from output relinking. Each node is polled once and its successor offered once. Scanning the heads array costs O(r), including empty entries. Total O(r+N log(r+1)) time, O(min(r,N)) heap workspace and one dummy node. It allocates no N-node result copy. The returned list aliases the original nodes, so callers must not expect their old list links to remain intact. The heads array itself is not rewritten.

Three official examples, 8000 isolated random sorted-run cases and two 10000-node boundary shapes pass. Identity sets verify every original node appears once, no new data nodes, no cycles, exact value order and unchanged head-array entries. JUnit adds 6000 random cases. Empty outer array and all-empty lists return null. Comparator.comparingInt avoids subtraction overflow, even though official values are narrower.

```java
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heads = new PriorityQueue<>(Comparator.comparingInt(n -> n.val));
        for (ListNode head : lists) if (head != null) heads.offer(head);
        ListNode dummy = new ListNode(), tail = dummy;
        while (!heads.isEmpty()) {
            ListNode node = heads.remove();
            ListNode following = node.next;
            tail.next = node; tail = node;
            if (following != null) heads.offer(following);
        }
        tail.next = null;
        return dummy.next;
    }
}
```

[Exact standalone class](../judge/nearly-23/Solution.java). The judge supplies ListNode; the local package adapter has a matching fixture. No online acceptance is claimed. This is a k-way frontier application, not a displacement window, and does not complete the next source row about Merge K Sorted Arrays. [Comparison](../comparisons/displacement-versus-run-frontiers.md).

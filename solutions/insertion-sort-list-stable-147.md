# Insertion Sort List, Stable Relinking

[LeetCode 147, Medium](https://leetcode.com/problems/insertion-sort-list/) asks for insertion sort on a singly linked list. I maintain ordered consumed nodes, save the unread successor, then put the current node after its insertion predecessor. There is no array to shift, but the predecessor search still matters.

[Practice hints](../problem-sets/insertion-sort-practice.md) · [Sorted prefix pattern](../patterns/incremental-sorted-prefix.md) · [Repository](../README.md)

## Contract and representation

The official list has 1 through 5000 nodes, values from -5000 through 5000. Return the sorted head. The judge supplies `ListNode`. The standalone below reuses every original node and allocates only one dummy node. Its extra stable identity behavior is useful for checking duplicate keys even though the official output shows only values. A null input is also handled by the same loop, beyond the stated nonempty domain.

Collecting values, sorting them and overwriting nodes would produce sorted values but would not teach linked insertion. Rebuilding new nodes would hide ownership and identity questions. The sorted consumed chain is the actual state here, not an auxiliary array.

## Separate unread and consumed nodes

The dummy points to the sorted consumed chain. tail is its final node, initially the dummy. remaining points to the unread chain. Save node= remaining and advance remaining to its old next before changing `node.next`. If the consumed chain is empty or its tail key is at most `node.val`, append the node and keep tail updated. Otherwise find the last consumed node with key at most the new key and insert after it.

![Diagram: insertion reasoning](../diagrams/insertion-sort-list-stable-147.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Consumed: 1c, 2b, 4a<br/>tail=4a<br/>Unread starts 3d"] --> B["Save unread successor<br/>Remove current 3d"]
 B --> C["Tail 4a is greater<br/>Find predecessor 2b"]
 C --> D["3d.next = 4a"]
 D --> E["2b.next = 3d"]
 E --> F["Consumed: 1c, 2b, 3d, 4a<br/>tail remains 4a"]
 F --> G["Unread chain separate<br/>Every original node retained"]
```

</details>

The exact native standalone is [Solution.java](../07-sorting-algorithms/judge/insertion-sort-list-stable-147/Solution.java). `ListNode` is supplied by the judge; the local harness supplies an equivalent minimal node type.

```java
/** ListNode is supplied by the judge. Existing nodes are relinked, not copied. */
class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        ListNode remaining = head;
        while (remaining != null) {
            ListNode node = remaining;
            remaining = node.next;
            if (tail == dummy || tail.val <= node.val) {
                tail.next = node;
                tail = node;
                tail.next = null;
            } else {
                ListNode before = dummy;
                // Pass equal keys so their original identity order stays unchanged.
                while (before.next != null && before.next.val <= node.val) {
                    before = before.next;
                }
                node.next = before.next;
                before.next = node;
            }
        }
        return dummy.next;
    }
}
```

## Why every node appears once

Before each iteration, the dummy chain contains exactly the consumed original nodes in sorted order, tail is its final node, and `tail.next` is null. The unread chain begins at remaining and is disjoint from consumed nodes. Saving the unread successor preserves the rest before relinking the current node.

An append is safe because its key is at least every consumed key. Clear its next to detach the unread suffix and make it the new tail. For an interior insertion, the append condition failed, so at least the old tail is strictly greater. The scan therefore stops at a predecessor whose next key is greater. Set `node.next` to that next node, then `before.next` to node. The old tail remains the final consumed node. Order, node ownership and chain termination are preserved.

The scan passes keys equal to the incoming key, so an incoming equal node is placed after earlier equal nodes. No node is copied, dropped or inserted twice. The number of unread nodes decreases by one each iteration. At termination all original nodes are consumed, and `dummy.next` is the sorted head. The dummy itself is not returned as part of the list.

## Trace actual links

For 4a->2b->1c->3d, append 4a to the empty consumed list. Save 2b's original successor 1c, then insert 2b after dummy, before 4a. Save 1c's successor 3d and insert 1c at the front. Finally insert 3d between 2b and 4a. The consumed list becomes 1c->2b->3d->4a. tail stays 4a after the first step.

For 2a->2b->1c, append 2a and 2b, then insert 1c before them. Result 1c->2a->2b retains equal identities. If the interior scan stopped before equal keys instead of passing them, stability would fail in examples where a later equal key must be inserted before a larger tail.

## Cost and append fast path

One link insertion after a known predecessor has O(1) updates. Finding that predecessor can inspect O(k) consumed nodes. In the worst case, append tests fail while each predecessor search crosses a growing prefix, giving O(n^2) time. For example, growing small ascending keys repeatedly inserted before one large trailing key make those scans long. Do not use a reverse list as the sole worst-case explanation for this forward-scan implementation; reverse keys insert at the front quickly.

The tail guard makes already sorted and equal-only input O(n). A reverse strictly decreasing input also takes O(n) here because every insertion goes at the front after constant comparisons. Other orders remain quadratic. Auxiliary space is O(1), with no recursion and one dummy node. That does not make predecessor search constant time.

The exact standalone passed 30007 independent local schedules, including both official examples, 30000 seeded duplicate-heavy arrays converted into nodes, all 5000-node boundaries for ordered/reverse/equal/random input and signed value endpoints. An independent stable reference sort determines exact expected node identities. Checks reject cycles, missing nodes, duplicate nodes, wrong order and a returned dummy. No online acceptance is claimed.

Do not overwrite `node.next` before saving the unread successor, forget tail on append, let the consumed tail retain an unread link, or construct a replacement list and call it in-place node sorting. For revision, draw the two disjoint chains before every write. Then explain why the append and interior cases preserve the same invariant. This extension is practice for 07.03, not completion of later linked-list source rows.

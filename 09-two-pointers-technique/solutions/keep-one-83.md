# 83, keep the first node of each sorted run

The [official Easy 83 problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) keeps one occurrence of each value in a sorted list. There are 0..300 nodes, each value is -100..100. An empty head is legal. This original implementation keeps the first existing node of every run, changes links and returns the original head. No replacement value nodes are allocated.

## Baseline and recognition

A simple allocating baseline can scan all nodes and append a new output node when the value changes. It takes O(n) time and O(u) output allocation for u distinct values. If original-node reuse is wanted, keep the current run's first object instead and skip its equal successors. Sorted order means a value cannot reappear after a larger value. No set is needed.

![Diagram: 83, keep the first node of each sorted run](../diagrams/keep-one-83.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A1(1),A2(1),B(2),C1(3),C2(3)"] --> B["Keep A1; bypass A2"]
 B --> C["A1.next=B; keep B"]
 C --> D["B.next=C1; bypass C2"]
 D --> E["C1.next=null; return A1"]
```

</details>

[Editable source](../diagrams/keep-one-83.mmd).

## Complete native Java

The platform supplies ListNode. This class compiles separately with a local matching node fixture; the packaged adapter has the same method body.

```java
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode kept = head;
        while (kept != null) {
            ListNode after = kept.next;
            while (after != null && after.val == kept.val) after = after.next;
            kept.next = after;
            kept = after;
        }
        return head;
    }
}
```

## Detailed trace and proof

Name original nodes A1(1), A2(1), B(2), C1(3), C2(3). kept starts A1. after starts A2 and skips it because its value equals A1's. after now B. Set A1.next=B, then kept=B. Its next C1 differs, so keep the link and move kept=C1. after skips C2 and reaches null. Set C1.next=null and finish. The returned chain uses A1,B,C1 in that order.

At each outer-loop boundary, earlier retained nodes are exactly the first representatives of earlier original runs. kept is the first node of the next run. The inner scan crosses only equal successors and stops at the next original run or null. Reconnecting kept to after preserves every future run, bypasses every extra copy in this run and keeps the first object. Moving kept to after restores the invariant. An acyclic list has finitely many nodes, and kept advances to a later run each time. Every run therefore contributes exactly one original representative.

## Costs and limits

Each node belongs to one run scan. The retained cursor does not restart the skipped prefix, so time is O(n), not O(n squared). Local references use O(1) extra space. This method neither changes values nor allocates retained nodes. Removed nodes may still exist through outside aliases; they are not necessarily destroyed or cleared.

The judge supplies a sorted acyclic list. This native class does not validate order, detect cycles or protect arbitrary malformed graphs. Those stronger library contracts would require separate design. All official values are ordinary payloads; no sentinel value is used. Null returns null and a singleton returns itself. A repeated final run must end in null after bypassing its extras.

## Tests, mistakes and interview checks

The local oracle counts original values independently, then chooses the first original object for each value. It checks the returned object sequence, exact next links, null termination and unchanged value fields. It covers every short sorted five-value list through length 12,30000 random official-domain lists, both official examples and long stress lists. This is local validation, not an online acceptance.

Do not advance kept by only one original node after skipping a run. Move it to after. Do not change values to simulate deletion if identity matters. Do not use this method for [82](singletons-82.md), where a repeated run contributes no node at all. Why can this result retain the original head? The first run always contributes its first node, unless the input is empty. Why no dummy? There is no policy that deletes the complete first run here.

Return to the [practice route](../problem-sets/run-deduplication-practice.md), then trace the [same objects under singleton selection](../worked-examples/run-retention-ledger.md).

[Chapter](../README.md) | [Repository](../../README.md)

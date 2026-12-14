# 82, reject every node of an originally repeated run

The [official Medium 82 problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) keeps only values that appeared once in the original sorted list. It has 0..300 nodes with values -100..100. For [1,1,2,3,3], the answer is [2], not [1,2,3]. The first node of a repeated run must disappear too.

## Baseline and delayed decision

A frequency baseline can count all values in a map, then build a retained chain from original nodes whose value count is 1. That takes O(n) expected hash work and O(u) frequency entries, under ordinary hashing assumptions. Sorted input lets me discover a value's complete frequency locally by closing its run, so I can remove the map.

Use a dummy predecessor before head. previous names the last retained node, or dummy before any retained node. read names the next unclassified run. The dummy's value 0 is never compared with input values. It is only a structural predecessor, so input 0 and negative values need no special treatment.

![Diagram: 82, reject every node of an originally repeated run](../diagrams/singletons-82.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Dummy; A1(1),A2(1),B(2),C1(3),C2(3)"] --> B["Repeated1; dummy.next=B"]
 B --> C["Singleton B; previous=B"]
 C --> D["Repeated3; B.next=null"]
 D --> E["Return B"]
```

</details>

[Editable source](../diagrams/singletons-82.mmd).

## Complete native Java

ListNode is supplied by the platform. The dummy is not part of the returned answer.

```java
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previous = dummy, read = head;
        while (read != null) {
            ListNode start = read;
            while (read.next != null && read.next.val == start.val) read = read.next;
            ListNode after = read.next;
            if (start == read) previous = start;
            else previous.next = after;
            read = after;
        }
        return dummy.next;
    }
}
```

## Detailed trace

For A1(1), A2(1), B(2), C1(3), C2(3), dummy.next begins A1 and previous=dummy. Save start=A1, advance read to A2, save after=B. start and read are different objects, so the run was repeated. Set dummy.next=B and keep previous=dummy. Continue read=B.

The B run has start==read and after=C1. Keep it and set previous=B. Continue read=C1. Advance to C2, save after=null, detect a repeated run and set B.next=null. Return dummy.next, which is B. The dummy handles complete head-run deletion without an exceptional branch.

For [1,2,3,3,4,4,5], keep 1 and 2, bypass the entire 3 run, bypass the entire 4 run, then keep 5. previous remains at 2 across both rejected runs, so 2.next eventually names 5. Advancing previous into a rejected run would break this chain.

## Correctness

At the outer boundary, the chain ending at previous contains exactly earlier original singleton-run nodes in order. previous.next names read, or the first node of the remaining suffix through the current link. All remaining original next transitions are intact. The run scan ends at the last node equal to start, so start==read precisely when the original run has length 1. Save after before bypassing anything.

For a singleton, keeping its existing link and moving previous to start extends the retained chain by exactly that object. For a repeated run, previous.next=after bypasses every member, while previous remains the retained predecessor. Set read=after to restore the boundary. No future run is lost. Each iteration consumes a nonempty original run, so read eventually reaches null in an acyclic list. The returned dummy.next is exactly the desired stable singleton chain.

## Cost, edges and tests

Each node is visited in one run, giving O(n) time and O(1) auxiliary references plus one dummy node. It is not zero allocation, but its allocation is constant. Retained result nodes are existing original nodes with unchanged value fields. Removed objects can still be reachable through outside aliases. The method does not promise to clear all removed links or destroy objects.

Null returns null. A single node is returned unchanged. All-equal input of length greater than 1 returns null. Repeated head and tail runs can both disappear. A zero-valued head is not confused with dummy. The judge guarantees sorted order and an acyclic list; this native solution does not add validation for arbitrary graphs.

Independent tests choose original objects whose values have global frequency 1, then check the exact returned object sequence, unchanged values and null termination. Every nondecreasing five-value list through length 12,30000 official-domain random lists, both official examples and 200000-node stress extensions pass locally. No online verdict is claimed.

Why save start rather than only a count? Comparing its identity with the last run node detects a one-node run directly. Why save after before relinking? It preserves the next unclassified run. Why can previous stay fixed across many rejections? No new retained node exists to replace it. Compare [83](keep-one-83.md), [the array delayed-commit pattern](../patterns/slow-fast-run-frontiers.md) and [the practice route](../problem-sets/run-deduplication-practice.md).

[Chapter](../README.md) | [Repository](../../README.md)

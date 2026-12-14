# 23. Merge k Sorted Lists

## The statement

An array of k linked lists, each sorted in ascending order. Merge them into one sorted list and return its head.

## Hints

1. The smallest node not yet taken is the head of one of the k lists.
2. A heap of those heads gives it in one read, and taking it moves that list on by one node.
3. When a list runs out it leaves the heap, so the merge ends when the heap is empty.

## The solution

```java
    /** Merge the k lists, each already sorted, into one sorted list. */
    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> fronts = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode head : lists) {
            if (head != null) {
                fronts.add(head);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!fronts.isEmpty()) {
            ListNode node = fronts.poll();
            tail.next = node;
            tail = node;
            if (node.next != null) {
                fronts.add(node.next);
            }
        }
        tail.next = null;
        return dummy.next;
    }
```

## Why one heap is enough

Each list is sorted, so the smallest node not yet used is always one of the k heads. The heap holds exactly those heads, so it never grows past k, and taking the root and pushing its successor costs one repair down the heap.

## What it costs

The nodes times the logarithm of the number of lists, with the heap holding one node per list. Merging two lists at a time instead would compare a node again in every round.

## The empty cases

An empty array of lists has no head to return, and a list that is empty never enters the heap, so both are answered without a special case in the loop.

![Diagram: merging k sorted lists](../diagrams/eft-solution-23.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Heap of the k heads] --> B[Take the smallest]
    B[Take the smallest] --> C[Push its next node]
    C[Push its next node] --> D[One sorted list]
```

</details>

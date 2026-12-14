[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 21. Merge Two Sorted Lists

## The statement

Two sorted linked lists are given by their heads. Return one sorted list made of all their nodes, splicing the existing nodes together rather than copying their values.

## Hints

1. Both lists are sorted, so the smallest value left is always one of the two heads.
2. A pointer at the end of the answer is enough: link the smaller head and move that list on.
3. When one list runs out, the rest of the other list is already sorted, so it can be attached whole.

## The solution

```java
/** LeetCode 21. Merge Two Sorted Lists. */
public final class Q21 {

    private Q21() {
    }

    /** A node of a singly linked list, which is what the problem hands over. */
    public static final class ListNode {

        final int value;
        ListNode next;

        public ListNode(int value) {
            this.value = value;
        }
    }

    /**
     * Merges two sorted lists into one sorted list by rearranging the links.
     *
     * <p>The front of the answer is whichever of the two heads is smaller, so a single pointer at the
     * end of the answer and one comparison per value is enough. A heap would work here too, but with
     * two lists one comparison already settles the smaller value, so the heap would only add work.</p>
     */
    public static ListNode mergeTwoLists(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (first != null && second != null) {
            if (first.value <= second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = first != null ? first : second;
        return dummy.next;
    }

    /** Builds a list from the values, in order. */
    public static ListNode of(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** Reads a list into an array. */
    public static int[] toArray(ListNode head) {
        int count = 0;
        for (ListNode node = head; node != null; node = node.next) {
            count++;
        }
        int[] out = new int[count];
        int at = 0;
        for (ListNode node = head; node != null; node = node.next) {
            out[at++] = node.value;
        }
        return out;
    }
}
```

## What it costs

One comparison per value linked, so the work is the total count and the space is three pointers. The dummy node removes the special case of the first link, and the tail of the longer list is attached in one step.

## On the official examples

- The lists 1, 2, 4 and 1, 3, 4 merge to 1, 1, 2, 3, 4, 4, and both 4s survive because nothing is ever dropped.
- Two empty lists merge to an empty list, and the answer is the null that follows the dummy node.
- An empty list and the list 0 merge to 0, which the final attach step puts in place without a comparison.

## Why two lists need no heap

A heap of cursors pays for finding the smallest of many fronts. With two lists there are two fronts and one comparison settles them, so a heap would add a repair on every value and decide nothing that the comparison did not already decide.

![Diagram: link the smaller head](../diagrams/mk-solution-21.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A dummy node starts the answer] --> B[Compare the two heads]
  B --> C[Link the smaller and move on]
  C --> D[Attach the rest of the longer list]
  D --> E[The answer needs no new nodes]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/k-way-merge-by-heap.md)
- [Super Ugly Number](super-ugly-number-313.md)
- [The row that teaches the reading](../notes/11-merge-k-sorted-lists.md)

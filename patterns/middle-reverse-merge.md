# Middle, Reverse, Merge

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/18-reorder-linked-list.md) | [Root](../README.md)

## Central idea and why it works

A question that pairs the front of a chain with its back can be answered by turning the back half round. Find the middle with two speeds, cut the chain there, reverse the back half, and the two halves both read forwards.

One pointer on each half then merges them in the order the question wants. Nothing is allocated, nothing is copied, and the only memory the route needs is three pointers.

## Recognition and preconditions

Use this when the answer interleaves the front and the back of one chain, or when the back half has to be read in reverse order.

- The chain must be writable, because the cut and the reversal both rewrite next references.
- The fast pointer must be tested before it is advanced, and its next reference before that one is followed.
- The cut must happen before the reversal, or the reversal turns the front half round as well.
- The merge must cut first: merging into a chain that still joins the halves writes a reference back into a node already in the chain, and the chain becomes a loop.
- The route must say which half keeps the middle node on an odd length.

![Diagram: Middle, reverse, merge](diagrams/middle-reverse-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One chain, two halves"]
 A --> B["Find the middle"]
 B --> C["Cut and reverse the back half"]
 C --> D["Merge one from each side"]
 D --> E["Close the last node"]
```

</details>

## Template implementation

The template is the in place route from the linked-list chapter, with the middle walk, the cut, the reversal and the merge kept together, and the counters kept apart from the logic.

```java
    public RNode bySplitting(RNode head) {
        reset();
        if (head == null || head.next == null) {
            return head;
        }
        RNode slow = head;
        RNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            moves += 2;
        }
        RNode second = slow.next;
        slow.next = null;
        writes++;
        RNode reversed = reverse(second);
        RNode first = head;
        while (reversed != null) {
            RNode nextFirst = first.next;
            RNode nextSecond = reversed.next;
            first.next = reversed;
            reversed.next = nextFirst;
            writes += 2;
            first = nextFirst;
            reversed = nextSecond;
            moves += 2;
        }
        return head;
    }
```

## Where it applies

- Reordering a chain into first, last, second, second last, which is row 14.18 and problem 143.
- Any question that pairs the two ends of one chain and may rewrite it.
- A route that needs the back half in reverse order, where reversing in place is cheaper than copying.
- Merging two chains of a known split, where the merge step is the same two writes per pair.

## Where it does not apply

- When the chain must not change, where copying the values out is honest and writes fewer references.
- When the middle is not wanted, where a single reversal is the whole job.
- When the chain may loop, where the middle walk never ends.
- When the two halves are separate chains rather than one, which is a plain merge with no cut.

## What it costs

The middle walk costs one step per two nodes. The cut costs one write. The reversal costs one write and one move per node of the back half. The merge costs two writes and two moves per pair.

On the five node lesson chain that is ten moves and seven writes, which is more writes than either copying route and no allocation at all. The route is linear in time and constant in space.

## Related guides

- [Find middle and reverse the second half](find-middle-reverse-second-half.md) is the middle and the reversal without the merge.
- [Slow and fast pointers](slow-fast-pointers.md) is the middle walk on its own.
- [Two-pointer ordered merge](two-pointer-ordered-merge.md) is the merge step when the two chains are already sorted.

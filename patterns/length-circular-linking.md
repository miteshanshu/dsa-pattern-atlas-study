# Length Calculation and Circular Linking

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/20-rotate-linked-list.md) | [Root](../README.md)

## Central idea and why it works

A rotation cuts a chain and swaps the two pieces, and the cut is measured from the end, which a chain cannot walk to. The technique answers that in two steps: count the chain so the cut becomes a position from the head, then close the chain into a ring so the nodes that fall off the end are already joined to the front.

The ring is what makes the second half cheap. Without it, moving the last nodes to the front means detaching them and reattaching them; with it, the last node points at the head and the only remaining decision is where to open the ring again.

## Recognition and preconditions

Use this when a chain is rotated, or when any cut position is counted from the end of a chain.

- The chain must be writable, because the route closes and opens it.
- The shift must be reduced by the length before the walk, or a shift larger than the length lands past the end.
- The length must be counted before the ring is closed, because the count is what makes the cut position computable.
- The ring must be opened again before the answer is returned, or every later walk never ends.
- A shift that reduces to zero must return the chain untouched, with no writes at all.

![Diagram: Count, ring, walk, cut](diagrams/length-circular-linking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the chain"]
 A --> B["Reduce k by the length"]
 B --> C["Join the tail to the head"]
 C --> D["Cut at the new tail"]
 D --> E["Two writes for any k"]
```

</details>

## Template implementation

The template is the circular route from the linked-list chapter. The count and the ring share one walk, the reduction happens before the second walk, and the counters are kept apart from the logic.

```java
    public TNode byCircular(TNode head, int k) {
        reset();
        if (head == null || head.next == null || k < 0 || k == 0) {
            return head;
        }
        int length = 1;
        TNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
            moves++;
        }
        passes++;
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        tail.next = head;
        writes++;
        TNode newTail = head;
        for (int i = 0; i < length - shift - 1; i++) {
            newTail = newTail.next;
            moves++;
        }
        TNode newHead = newTail.next;
        newTail.next = null;
        writes++;
        return newHead;
    }
```

## Where it applies

- Rotating a chain by k places, which is row 14.20 and problem 61.
- Any cut position measured from the end of a chain, where the length turns it into a walk from the head.
- Splitting a chain at a position given as a distance from the end.
- A route that must not allocate, where a copy and rebuild is not allowed.

## Where it does not apply

- A chain whose length is already known, where the count can be skipped and only the two writes remain.
- A rotation of an array or a string, where any position is reachable by index and no ring is needed.
- A chain that must not change, where the values have to be copied out instead.
- A chain that may already loop, where the count never finishes.

## What it costs

The count costs one move per node after the first, the ring one write, the walk to the new tail up to the whole chain, and the cut one write. So the route costs two writes whatever the length and whatever the shift, and at most two passes in moves.

The write count is the reason to prefer it: a copy and rebuild writes about three times the length, and a three reversal route writes about twice the length. What the technique spends instead is the count pass, which cannot be skipped on a bare chain.

## Related guides

- [Circular traversal](circular-traversal.md) is the ring on its own, without the cut.
- [Reversal algorithm](reversal-algorithm.md) is the three reversal route that answers the same question with more writes.
- [Reverse merge spare tail](reverse-merge-spare-tail.md) is another route whose cost is a couple of writes and a walk.

# Find Middle and Reverse the Second Half

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/17-check-palindrome.md) | [Root](../README.md)

## Central idea and why it works

A question about a chain's two ends can be answered from one end if the second end is built. Find the middle with two speeds, reverse everything from the middle to the last node, and the chain now has two halves that face each other.

Two pointers, one at the head and one at the old last node, then walk in step. Every step compares the pair the definition asks about, so the answer needs no index, no length and no second structure.

## Recognition and preconditions

Use this when the answer pairs the first node with the last, the second with the second last, and so on, and the chain may be rewritten.

- The fast pointer must be tested before it is advanced, and its next reference before that one is followed, or an even length reads past the end.
- The chain must be writable, because the reversal rewrites one next reference per node of the second half.
- The route must say whether it restores the chain, and the caller must be told which it did.
- The second half starts at the middle node on an odd length, so that node is compared with itself.

![Diagram: Finding the middle and reversing the second half](diagrams/find-middle-reverse-second-half.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One chain, one middle"]
 A --> B["Slow one step, fast two"]
 B --> C["Cut after the middle"]
 C --> D["Reverse the second half"]
 D --> E["Walk both halves together"]
 E --> F["Restore or leave reversed"]
```

</details>

## Template implementation

The template is the reversed half route from the linked-list chapter, with the middle walk, the reversal and the optional restore kept together so the restore cannot be forgotten by accident.

```java
    public boolean byReversedHalf(PNode head, boolean restore) {
        reset();
        PNode slow = head;
        PNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            moves += 2;
        }
        PNode reversed = reverse(slow);
        PNode left = head;
        PNode right = reversed;
        boolean answer = true;
        while (right != null) {
            comparisons++;
            if (left.value != right.value) {
                answer = false;
                break;
            }
            left = left.next;
            right = right.next;
            moves += 2;
        }
        if (restore) {
            reverse(reversed);
        }
        return answer;
    }

    private PNode reverse(PNode head) {
        PNode previous = null;
        PNode node = head;
        while (node != null) {
            PNode next = node.next;
            node.next = previous;
            previous = node;
            node = next;
            writes++;
            moves++;
        }
        return previous;
    }
```

## Where it applies

- Checking whether a chain is a palindrome, which is row 14.17 and problem 234.
- Any question that pairs the first node with the last, where the chain may be rewritten.
- A route that reverses the second half and then merges the two halves, which is the next row of the chapter.
- Reversing only a suffix of a chain, where the middle walk is the cheapest way to find the suffix's first node.

## Where it does not apply

- When the chain must not change and cannot be restored, where copying the values out is honest and cheaper in moves.
- When the values are cheap to copy and the length is short, where the copy is plainly the simpler route.
- When the chain may contain a loop, where the middle walk never ends.
- When the comparison is by node identity rather than value, which is a different question about two chains.

## What it costs

The middle walk costs one step per two nodes. The reversal costs one write and one move per node of the second half, and the restore costs the same again. The comparison costs one per node of the second half, which is one more than half the chain on an odd length.

On the seven node lesson chain that is twenty-two moves, eight writes and four comparisons, against seven moves and three comparisons for copying the values out. The route is linear in time and constant in space, and it is the only one of the three routes with a constant space bill.

## Related guides

- [Slow and fast pointers](slow-fast-pointers.md) is the middle walk on its own, without the reversal.
- [In-place algorithms](in-place-algorithms.md) covers the family this route belongs to, where the structure is changed to save the storage.
- [Two pointers that switch](two-pointer-switching.md) is the other way two pointers meet on one chain, by walking the same total distance.

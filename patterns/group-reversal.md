# Group Reversal

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/19-reverse-nodes-in-k-groups.md) | [Root](../README.md)

## Central idea and why it works

A chain has no length, so a rule that reverses it in blocks of k cannot know where a block ends until it has walked it. Group reversal is that rule: count k nodes from the node before the block, and only if the k th node exists, rewire the block.

The count is what separates this from a plain reversal. A plain reversal reverses everything it reaches, because the end of the chain is its boundary. A group reversal has to refuse the last block when it is short, and it can only refuse it before writing anything.

## Recognition and preconditions

Use this when a chain is reversed in fixed size blocks, or when a question reverses "every group of k" and leaves a short tail alone.

- The chain must be writable, because a reversal rewrites next references.
- The block size is a constant k, not a fraction of the length, so the count is k steps and not a halving.
- A node before the first block is needed, because the first block's near end join writes to it. A dummy node supplies it.
- The count must start on the node before the block, or the arithmetic lands one node past the block.
- The route must be able to tell a full block from a short one without writing, which is what the count answers.

![Diagram: Test k nodes, then rewire](diagrams/group-reversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One chain, group size k"]
 A --> B["Test the next k nodes"]
 B --> C["Rewire that group"]
 C --> D["Join it to what follows"]
 D --> E["Repeat; tail stays"]
```

</details>

## Template implementation

The template is the in place route from the linked-list chapter. The count is the first loop and the rewiring is the second, and the counters are kept apart from the logic.

```java
    public KNode byReversal(KNode head, int k) {
        reset();
        if (head == null || k <= 1) {
            return head;
        }
        KNode dummy = new KNode(0, head);
        KNode before = dummy;
        while (true) {
            KNode groupEnd = before;
            for (int i = 0; i < k && groupEnd != null; i++) {
                groupEnd = groupEnd.next;
                moves++;
            }
            if (groupEnd == null) {
                break;
            }
            before = reverseGroup(before, groupEnd);
            groups++;
        }
        return dummy.next;
    }
```

## Where it applies

- Reversing every full group of k in a chain, which is row 14.19 and problem 25.
- Any block reversal where a short block must be left in its own order.
- A chain processed in windows of a fixed size, where the window is a run of nodes rather than a range of indices.
- A route that must keep the chain's own nodes, where a rebuild from an array is not allowed.

## Where it does not apply

- A plain reversal of the whole chain, where the boundary is the end and no count is needed.
- A reversal of a range with known ends, where the two ends are given rather than counted.
- An array, where the length is known and the blocks can be indexed directly.
- A chain that may loop, where the count never finishes.

## What it costs

The count costs k moves per block and one more failing count for the tail. The rewiring costs k moves and k plus one writes per block. So a chain of n nodes in blocks of k costs about two passes in moves and one write per node plus one per block.

That is more moves than a route that measures and rewires in one pass, which is the honest trade this technique makes: it walks each block twice to avoid holding the block anywhere. The stack form of the same rule touches each node once and holds k references, and the recursion holds a frame per block.

## Related guides

- [Pointer rewiring](pointer-rewiring.md) is the write inside a group, which this guide calls once per group.
- [Three-pointer technique](three-pointer-technique.md) is the same three references without a group boundary.
- [Recursive pointer reversal](recursive-pointer-reversal.md) is the recursion form of the same rule.
- [Middle, reverse, merge](middle-reverse-merge.md) reverses one half of a chain, where the boundary is the middle rather than a count.

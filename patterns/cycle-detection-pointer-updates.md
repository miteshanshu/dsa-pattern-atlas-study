# Cycle Detection with Pointer Updates

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/12-remove-cycle.md) | [Root](../README.md)

## Central idea and why it works

Detection is read-only: two references at different speeds meet inside a loop and never change a node. This technique adds the write. Once the loop is known, one reference in it closes the loop, and cutting that reference turns the chain back into a chain that ends.

The write belongs to the loop's last node, not to its first. The first node is reached from the tail, so cutting the reference that leads into it would cut the tail off. Walking round the loop from the first node until a node's next reference is that first node finds the closing link, and setting it to nothing is the whole repair.

## Recognition and preconditions

Use this when a chain is known or suspected to loop and the caller wants a chain that ends, and when keeping every node matters more than keeping the loop.

- The loop must be reachable from the head that is passed in. A chain handed over from inside its loop is a different shape and this technique does not apply.
- Every node must have at most one next reference, so exactly one reference closes the loop.
- The caller must accept the write. A shared chain is changed for everyone holding it.
- Nothing is freed. The nodes stay allocated and stay in the chain, so a caller that expected a collection has to do that itself.

![Diagram: Cycle detection with pointer updates](diagrams/cycle-detection-pointer-updates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Detect the loop"]
 A --> B["Find the entry"]
 B --> C["Find the closing link"]
 C --> D["Write one reference"]
 D --> E["The chain ends"]
```

</details>

## Template implementation

```java
    public static Node removeCycle(Node head) {
        Node entry = entry(head);
        if (entry == null) return null;
        Node last = entry;
        while (last.next != entry) last = last.next;
        last.next = null;
        return entry;
    }
```

Keep the compiled class that owns this method and its entry and meetPoint helpers: the template is checked as an exact excerpt of that source.

## Invariant and proof

A chain reachable from its head has at most one loop, because each node has one next reference and the first repeat closes the walk. The closing reference is unique: it is the one whose target is the loop's first node and whose source is inside the loop. Cutting it removes the loop and changes nothing else, so the values read in order are exactly the values that would have been read if the loop had never been closed.

The checked implementation is exercised on a chain of every length from one to twelve with the loop at every position, including none, and against a reference that knows where the join was made: the entry, the write count and the chain after removal all agree.

## Detailed dry run

Three, two, zero, minus four with the last node pointing at the second node. Detection meets on the minus four after three tortoise steps and six hare steps, the entry phase returns the two after one step, and walking round from the two gives zero, then minus four, whose next is the two. That reference is cut, one write, and the chain reads three, two, zero, minus four.

The alternative route counts the loop as three, moves a reference three steps ahead of the head to the minus four, aligns both on the two, and cuts the same reference. Same result, more walking.

## Complexity and storage model

Time is the distance to the meeting plus the walk round the loop, and space is two references. The length route adds one measured pass of the loop. Marking nodes or storing them costs one unit per node and needs no second phase at all.

## Failure cases and alternatives

- Cutting the reference into the entry instead of the one out of the loop's last node, which cuts the tail off.
- Writing when there is no loop, which changes a correct chain for nothing.
- Assuming the loop is gone because detection reported one: the write is the repair, and the tests check the chain after it.
- Freeing or reusing nodes, which this technique does not do and should not be assumed to do.
- Running it on a chain another part of the program is walking, which sees the loop disappear mid-walk.

## Practice and revision

The chapter's practice route uses 138 and 2807 for the pointer-writing half and says that neither removes a loop. Revision questions: why the closing link is unique, why the cut is not at the entry, what a chain of one node pointing at itself looks like after the cut, and why the length route walks further.

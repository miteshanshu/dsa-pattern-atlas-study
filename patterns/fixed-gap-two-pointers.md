# Two Pointers with a Gap

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/15-remove-nth-node-from-end.md) | [Root](../README.md)

## Central idea and why it works

Two pointers walk the same structure and the distance between them never changes. One pointer takes the lead and the other follows at a fixed distance, so the follower's position is known the moment the leader's is.

The distance is the whole state. Setting it once and moving both pointers by the same step keeps it true, so a fact about the end of the structure becomes a fact about the follower without counting the structure first.

## Recognition and preconditions

Use this when a position has to be found from the far end, or when a window of fixed width has to slide, and a second pass is expensive or impossible.

- The structure must be walkable in one direction from a known start.
- The distance must be known before the walk, or cheap to compute in one pass, as a window's width is.
- The leader must be able to run off the end, because that is the signal the follower has arrived.
- If the follower can land on the node that has to change, the distance is one too small; set it one wider.

![Diagram: Two pointers with a gap](diagrams/fixed-gap-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One pointer takes the lead"]
 A --> B["Gap set to the distance asked"]
 B --> C["Both move one step at a time"]
 C --> D["The gap never changes"]
 D --> E["Lead ends, trail is placed"]
```

</details>

## Template implementation

The template is the single-pass removal from the linked-list chapter: a dummy so the head is an ordinary node, a lead set n plus one ahead, then both pointers moved together.

```java
    public RNode removeGap(RNode head, int n) {
        reset();
        passes = 1;
        RNode dummy = new RNode(0, head);
        RNode lead = dummy;
        for (int step = 0; step < n + 1; step++) {
            lead = lead.next;
            moves++;
        }
        RNode trail = dummy;
        while (lead != null) {
            lead = lead.next;
            moves++;
            trail = trail.next;
            moves++;
        }
        trail.next = trail.next.next;
        writes++;
        return dummy.next;
    }
```

## Where it applies

- Removing or reading the n th node from the end of a chain in one pass, which is row 14.15 and problem 19.
- Rotating a chain by a count, where the new head is a fixed distance from the end.
- Sliding a window of fixed width over an array, where the two ends are the pair and the width is the gap. Problems 1052 and 2134 in the chapter are this shape.
- Any place where a position counted from the end is needed and the length is not known.

## Where it does not apply

- When the structure has back pointers, the position can be read directly and the gap buys nothing.
- When the distance is unknown until the whole structure is seen and cannot be computed in one pass, the gap needs a count first, which is the two-pass route.
- When the structure can only be read once and neither pointer can be held, the technique does not fit at all.

## What it costs

One pass and about two pointer moves per element, which is the same order as the two-pass route with one fewer traversal. The chapter's measured numbers are on the [forms page](../14-linked-list/comparisons/rn-forms.md).

## Related guides

- [Two Pointers with a Dummy Node](two-pointers-dummy-node.md) is the placeholder trick this guide leans on to make the head an ordinary node.
- [Two Pointers](two-pointers-boundaries.md) is the guide for two pointers that close in on each other rather than hold a distance.

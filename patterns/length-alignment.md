# Length Alignment

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/16-find-intersection.md) | [Root](../README.md)

## Central idea and why it works

Two structures of different lengths cannot be compared position by position until the extra length is removed. Measure both, advance the longer one by the difference, and from then on one step each keeps the two positions level.

The measurement is the price and the guarantee: after it, every comparison is between positions that line up, and the walk stops at the first shared element.

## Recognition and preconditions

Use this when two structures must be walked in step but their lengths differ, and the lengths are cheap to take.

- Both structures must end, or the measurement never finishes.
- The structures must not change between the measurement and the walk.
- The difference must be taken from the longer one, in the direction the walk goes.
- The comparison must be of identity or position, not of value, when the question is about shared structure.

![Diagram: Length alignment](diagrams/length-alignment.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Measure both structures"]
 A --> B["Advance the longer by the difference"]
 B --> C["Both now have equal distance left"]
 C --> D["Walk in step"]
```

</details>

## Template implementation

The template is the alignment route from the linked-list chapter: two counts, the difference advanced on the longer chain, then one walk in step.

```java
    public INode byAlignment(INode first, INode second) {
        reset();
        int firstLength = 0;
        for (INode node = first; node != null; node = node.next) {
            firstLength++;
            moves++;
        }
        int secondLength = 0;
        for (INode node = second; node != null; node = node.next) {
            secondLength++;
            moves++;
        }
        INode longer = firstLength >= secondLength ? first : second;
        INode shorter = firstLength >= secondLength ? second : first;
        for (int step = 0; step < Math.abs(firstLength - secondLength); step++) {
            longer = longer.next;
            moves++;
        }
        while (longer != shorter) {
            comparisons++;
            longer = longer.next;
            moves++;
            shorter = shorter.next;
            moves++;
        }
        comparisons++;
        return longer;
    }
```

## Where it applies

- Finding the first shared node of two chains, which is row 14.16 and problem 160.
- Adding two numbers held as strings or arrays of different lengths, as in problem 415, where the same alignment is done by letting each pointer run out on its own sequence.
- Any merge or comparison of two sequences where the front must be levelled before the walk.

## Where it does not apply

- When a second pass is impossible, which is exactly the case switching handles.
- When the structures change while being measured.
- When the lengths are equal, where the measurement is pure overhead.

## What it costs

One traversal of each structure plus the walk, so linear time and constant space. The comparisons are the shorter walk, which makes the route predictable and cheap in comparisons when the difference is large.

## Related guides

- [Two Pointers that Switch](two-pointer-switching.md) reaches the same answer without measuring anything.
- [Two Pointers with a Gap](fixed-gap-two-pointers.md) holds a fixed distance instead of levelling two starts.

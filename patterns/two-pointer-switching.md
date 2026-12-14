# Two Pointers that Switch

[Linked List](../14-linked-list/README.md) | [Main lesson](../14-linked-list/notes/16-find-intersection.md) | [Root](../README.md)

## Central idea and why it works

Two pointers walk two structures and each one, on reaching the end of its own structure, continues on the other. Both therefore walk the same total distance, and the first position they share is the answer.

The argument is about totals, not about lengths. If the first structure has a nodes before the join and the second b, both pointers walk a plus b plus the shared part, so they arrive together whatever the lengths are.

## Recognition and preconditions

Use this when two structures of unknown length must be compared position by position and the join, or the first shared element, is the answer.

- Both structures must end, or the walk never terminates.
- A pointer must be allowed to stand past the end, because that is where the switch happens.
- The comparison must be of identity or of position, not of value, when the question is about shared structure.
- Both pointers must switch, or the totals stop being equal.

![Diagram: Two pointers that switch](diagrams/two-pointer-switching.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One pointer per structure"]
 A --> B["Both move one step"]
 B --> C["A pointer that reaches the end"]
 C --> D["Continues on the other structure"]
 D --> E["Equal totals make them meet"]
```

</details>

## Template implementation

The template is the switching route from the linked-list chapter, written with a switch counter so the tests can assert that both pointers really switch.

```java
    public INode bySwitching(INode first, INode second) {
        reset();
        INode left = first;
        INode right = second;
        while (left != right) {
            comparisons++;
            if (left == null) {
                left = second;
                switches++;
            } else {
                left = left.next;
                moves++;
            }
            if (right == null) {
                right = first;
                switches++;
            } else {
                right = right.next;
                moves++;
            }
        }
        comparisons++;
        return left;
    }
```

## Where it applies

- Finding the first node two chains share, which is row 14.16 and problem 160.
- Comparing two sequences where the effective lengths differ and neither may be rebuilt, as in problem 844.
- Any pair of structures where walking both fully costs the same as walking one twice, so the longer route is free.

## Where it does not apply

- When the lengths are known and the difference is large, measuring the difference costs fewer comparisons than switching does.
- When one structure can loop, or when a pointer may not be null.
- When the two structures are not the same kind and a pointer cannot continue on the other.

## What it costs

Linear in the total length, with constant space, and no length pass at all. The comparisons grow with the sum of the lengths, which is why equal-length structures make it the cheaper route.

## Related guides

- [Length Alignment](length-alignment.md) is the other route to the same answer, and the one that measures the difference first.
- [Two Pointers with a Gap](fixed-gap-two-pointers.md) holds a distance constant rather than letting the pointers meet.

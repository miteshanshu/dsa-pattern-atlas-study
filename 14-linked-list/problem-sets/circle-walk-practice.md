[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one walk

The row's technique is a traversal that has no natural end, so every one of these problems has to decide what stops a walk. Two of them are about a circle and one counts its way along a straight list before cutting it. All three are free and unused in both repositories before this row.

All three are Medium. The page says so rather than reaching for an Easy that does not carry the walk: the Easy problems on linked lists in both repositories are already used by one of them.

## Medium: 61, Rotate List

A list is rotated to the right by k places. The official limits are up to five hundred nodes, values from minus a hundred to a hundred, and a shift up to two billion, which is larger than any list and has to be reduced before it is used.

It fits the row closely. The list is joined into a circle, the new tail is found by walking, and the circle is cut: two writes and two walks, and the join is the row's own shape. Without the join the rotation would have to be built from the front, which is a different list.

## Medium: 457, Circular Array Loop

An array of non-zero jumps is walked from an index, moving forward or backward by the value there, wrapping at both ends. A cycle is a walk that returns to an index it has already seen, of length more than one, with every jump in the same direction. The official limits are up to five thousand indices and jumps up to a thousand.

It fits the row closely in shape and not in storage: the next node is computed instead of stored, so the circle is the index arithmetic. The solution keeps two walkers at different speeds inside one direction, which is the counted walk of this row with a second walker as the count.

## Medium: 725, Split Linked List in Parts

A list is split into k consecutive parts whose lengths differ by at most one, with the earlier parts longer. The official limits are up to a thousand nodes, values from zero to a thousand, and k from one to fifty.

It fits the row weakly, and the page says so: the list is straight, not circular. What it shares is the first half of a circular walk, the count, because the part sizes cannot be chosen until the length is known, and the cuts are the same one write each that a removal uses.

## What the three do not do

None of the three is solved by copying the lesson class. The first joins and cuts a straight list, the second has no nodes at all, and the third counts and then cuts without ever closing a circle.

The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

![Diagram: The practice route](../diagrams/circle-walk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["61: join, walk, cut"] --> B["457: jump until an index returns"] --> C["725: count first, then cut"] --> D["Each one decides what stops a walk"]
```

</details>

## How to work through them

Start with 61 and write down what the shift modulo the length means, because that reduction is the whole difference between a walk of two billion steps and a walk of five hundred. Then do 457 and note that the direction check is what separates a cycle from a path that changes its mind. Leave 725 last, and before reading the solution ask why the length has to be known before any part can be cut.

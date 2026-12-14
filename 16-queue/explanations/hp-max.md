[Queue](../README.md) | [Repository root](../../README.md)

# The Same Block Read the Other Way

## One comparison, turned around

A max heap is the min heap with every comparison reversed. The offer still writes at the end and sifts up, the poll still takes the root and sifts down, and the block still holds a complete tree in level order. What changes is which way the comparison points: a parent is never smaller than its children, and a sift down follows the larger child.

Nothing else changes. The arithmetic is identical, the growth is identical, and the number of cells touched by an offer or a poll is the same.

## Why two classes rather than one with a flag

A single class with a `boolean minFirst` field would be shorter, and it would hide the thing the row is teaching: that the two heaps differ in exactly one place. Two classes put the reversed comparison side by side with the original, and the reader can see that the sift up, the sift down and the growth are the same code.

The cost is a duplicated block. In a lesson that is a fair trade, because the duplication is the diagram.

## The lesson, both heaps

The same six values, `5`, `3`, `8`, `1`, `9`, `2`, go into both.

- The min heap answers `1` at the root and drains in the order `1`, `2`, `3`, `5`, `8`, `9`.
- The max heap answers `9` at the root and drains in the order `9`, `8`, `5`, `3`, `2`, `1`.
- The min heap sifted up four times and the max heap three. The same values, offered in the same order, settle differently, because each one walks up until its parent beats it and the two blocks disagree about who beats whom.
- Both report six offers, six polls, four sift downs, fifteen comparisons, one growth and a peak of six.

The comparison count being equal is not a coincidence to rely on. It is equal here because both blocks happened to walk the same total distance; a different script gives different counts.

## When the max heap is the right one

- When the question asks for the largest value repeatedly, such as the heaviest stone, the fullest pile or the highest priority.
- When a scan has to keep the `k` smallest values and drop the rest, the max heap holds the survivors and its root is the one to drop.
- When a schedule has to run the most urgent job next.

The mirror rule is the one to remember: the heap whose root is the value you want to read is the heap you keep, even when the question is about the other end. Keeping the `k` smallest values is a max heap problem, because the value to throw away is the largest of the kept ones.

## Where it goes wrong

- Reversing the comparison in the sift up but not in the sift down, which produces a block that is half ordered.
- Reversing the comparison in both sifts but not when picking the child, which follows the smaller child and leaves the larger one below.
- Keeping a min heap and negating the answers, which works for integers and stops working the moment the values are not numbers.
- Reading a max heap as if its block were sorted descending, which it is not: only the root is in its final place.


![Diagram: the max heap mirrors the min heap](../diagrams/hp-max.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The same block, comparisons reversed"]
 A --> B["The root is the largest value"]
 B --> C["Polls answer largest first"]
```

</details>

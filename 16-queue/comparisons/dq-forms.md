[Queue](../README.md) | [Repository root](../../README.md)

# A Ring, a Chain and a Library Deque

## Three ways to keep both ends open

All three answer from the front and the back in constant time. They differ in what the ends cost to keep, and in what happens when the deque reaches its ceiling.

## The ring

- One block, a head, a tail and a size, with every index move taken modulo the length.
- Both ends are one index move and one write, so neither end is cheaper than the other.
- The block is fixed, so a full deque refuses a write at either end.
- The values sit in ring order in the block, so the layout changes as the deque fills from different ends.

## The chain

- A doubly linked list, with a node at each end and links in both directions.
- A write at either end adds a node, and a removal at either end drops one, both in constant time and with no modulo.
- Nothing is fixed, so the space follows the peak rather than a declared ceiling.
- Each value costs a node and two links, and the block's locality is gone.

## The library deque

- The container grows and shrinks, and both ends are constant time.
- There is no refusal to handle and no index arithmetic to get wrong.
- The mechanism is the library's, so the code says less about what the ends cost.
- It is the reference the ring is checked against, which is the best use of it in a lesson.

## The lesson, all three

The lesson fills four cells from both ends, refuses one back write, removes one value from the back and one from the front.

- The ring moves the head back twice and the tail on twice, refuses the fifth write, then reuses the cell the back removal freed.
- A chain would accept the fifth write, because it has no ceiling, and would hold five values.
- A library deque would accept it too, and would answer the same values from both ends.

## Choosing between them

Choose the ring when the deque has a ceiling and both ends have to cost the same. Choose the chain when the size is nobody's business and the ends matter more than the layout. Choose the library deque when the ends are the point of the code and the mechanism is not.

## One line about the queue

A queue is this deque with the front writes and the back removals removed. The modulo, the size and the refusal all stay, and the ring does not change; only the number of open ends does.


![Diagram: three containers, two open ends](../diagrams/dq-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A ring keeps both ends cheap"]
 A --> B["A chain adds nodes at each end"]
 B --> C["Both answer from either end"]
```

</details>

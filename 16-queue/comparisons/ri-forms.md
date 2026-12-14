[Queue](../README.md) | [Repository root](../../README.md)

# A Ring, a Shifting Array and a Deque

## Three ways to keep a queue in order

All three release the oldest value first. They differ in what a poll costs once the queue has been running for a while.

## The shifting array

- The values sit at the front of the block and a poll removes the first one.
- Every poll after the first has to move the rest one cell left, so a poll costs as much as the queue is long.
- Nothing wraps and no index arithmetic is needed, which is why it is the first version everybody writes.
- The cost is quadratic over a long run of polls, which is exactly what the ring removes.

## The ring

- A head index, a tail index and a size, with every move taken modulo the length.
- A poll is one read and one increment, whatever the queue holds.
- The block is fixed, so a full ring refuses rather than growing.
- The values sit out of order in the block and in order in the queue, which is the price of the cheap poll.

## The library deque

- The container grows and shifts nothing, so every call is constant time.
- There is no refusal to handle and no index arithmetic to get wrong.
- The space follows the peak rather than a declared ceiling.
- The wrap and the growth are the library's, so the code says less about the mechanism.

## The lesson, all three

The lesson offers `10`, `20`, `30` and `40` into four cells, refuses `50`, polls twice and offers `50`.

- The ring writes at zero, one, two, three and then zero again, so the fifth accepted offer lands in the cell the first poll emptied.
- A shifting array would move three values on the first poll and two on the second, five moves for two polls.
- A deque would accept `50` without refusing, and would hold five values rather than four.

## Choosing between them

Choose the ring when the queue has a ceiling and the cost of a poll has to be flat. Choose the shifting array when the queue is short and the code should be obvious. Choose the deque when the size is nobody's business and the mechanism is not the lesson.

## One line about the stack

A stack is the same ring with the poll moved to the back. The modulo, the size and the refusal all stay; only which end moves changes.


![Diagram: three containers, one order](../diagrams/ri-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A ring keeps a fixed block"]
 A --> B["A list shifts or copies"]
 B --> C["Both answer first in first out"]
```

</details>

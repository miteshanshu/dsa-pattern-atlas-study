[Queue](../README.md) | [Repository root](../../README.md)

# A Bounded Ring and a Growing Deque

## The same four calls, two guarantees

Both containers keep first in first out. They differ in what happens when the queue fills and in what each call is allowed to answer.

## The bounded ring

- The length is fixed when the queue is created and never changes.
- An offer on a full queue answers `false` and changes nothing, so the caller decides what to do.
- The size and the capacity are two numbers, and the capacity is the ceiling on the size.
- The cells are reused by the wrap, so an unbounded number of operations fits in a fixed block.
- The space is the capacity whether or not the queue is full.

## The library deque

- The container grows as values arrive, so an offer is always accepted.
- There is no refusal to handle, which means the caller cannot learn that the queue is under pressure.
- The space follows the peak size rather than a declared ceiling.
- The wrap and the growth are the library's problem, so the code is one call per operation.

## The lesson, both ways

The lesson offers `5`, `9` and `2`, then `11`, then polls twice and offers `7`.

- The ring refuses `11` and reports four accepted offers and one refusal.
- A growing deque would accept `11` and hold four values, so the peak would be four rather than three.
- Both answer `5` for the first peek and `2` after the two polls, because the order is the same either way.

## When to choose which

Choose a bounded ring when the ceiling is part of the design: a buffer between a fast producer and a slow consumer, a fixed window of recent values, or any place where refusing is better than growing without limit. Choose a growing deque when the queue is only a means to an answer and its size is not a fact anybody needs.

## The stack, one line away

A stack is the same block with the poll moved to the back. Everything else about the contract stays: the offers are answered, the empties refuse, and the size is a number. Only the order changes.


![Diagram: a fixed ceiling and a moving one](../diagrams/fifo-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The ring has a fixed size"]
 A --> B["The library deque grows"]
 B --> C["Both keep first in first out"]
```

</details>

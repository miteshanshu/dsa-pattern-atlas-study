[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Answer the Newest First

## One queue with rotation

- A push is one enqueue at the back.
- A pop rotates `size - 1` times and removes the front.
- A peek rotates `size` times in total and restores the line.
- One container, one rule, and the cost is paid at removal.

## Two queues with a drain

- A push enqueues into the spare queue and drains the full one behind it, then swaps the names.
- A pop is one dequeue from the front of the full queue.
- A peek reads the front and changes nothing.
- Two containers, and the cost is paid at insertion.

## A block, a deque or a stack

- A push writes above the top and a pop takes the top away, with no moving at all.
- The newest value is one index away in every call.
- This is the right choice whenever the container is not restricted, and the row before this one shows the same conclusion from the other side.

## How to choose

- Restricted to queue operations only: rotation on one queue, or the drain on two. Rotation is the smaller structure and the drain has the cheaper removal.
- Free to choose the container: a block or a deque, because both answer the newest value in constant time.
- Counting matters more than the worst case: the drain at push time is easier to bound, because the number of moves equals the number of values already held.

## What none of them avoid

Every one of these structures answers one end. The value that leaves last is the value that arrived first, and the work of turning that around has to be paid somewhere: at the push, at the removal, or not at all when the container allows the other end.


![Diagram: three containers, one order](../diagrams/rs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One queue rotates at removal"]
 A --> B["Two queues drain at insertion"]
 B --> C["Both cost one move per value"]
```

</details>

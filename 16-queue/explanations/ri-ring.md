[Queue](../README.md) | [Repository root](../../README.md)

# A Head, a Tail and a Size

## The shape

`CircularQueue` keeps one block and three numbers. `head` is the index of the oldest value, `tail` is the index where the next offer writes, and `size` is how many values are waiting. The length is the block's own and never changes.

The invariant is one line: the tail is where the head plus the size lands on the ring. Written as arithmetic, `tail == (head + size) % length`. Everything else in the class follows from it.

## Why the size cannot be dropped

Two indices alone cannot tell an empty ring from a full one, because both states have `head == tail`. The usual fix leaves one cell empty and calls the ring full when the tail is one behind the head, which costs a cell and makes the capacity a lie.

Keeping the size costs one integer and answers both questions in one read. It also gives the peak and the emptiness test for free.

## The moves

- An offer writes `values[tail]`, then sets `tail = (tail + 1) % length`.
- A poll reads `values[head]`, then sets `head = (head + 1) % length`.
- Nothing else moves, and no value is ever copied.

When the tail passes from the last cell to zero the ring has wrapped, and the class counts that, because the wrap is the moment the ring earns its name.

## The lesson, index by index

- Offers of `10`, `20`, `30` write at zero, one and two. The tail is at three.
- The offer of `40` writes at three and moves the tail to `(3 + 1) % 4`, which is zero. That is the first wrap.
- The offer of `50` is refused, because the size is four and the length is four.
- Two polls read zero and one, and move the head to two.
- The offer of `50` writes at the tail's zero, which is a cell the head has already passed, and moves the tail to one.

After that the queue holds `30`, `40` and `50` in that order, with the head at two and the tail at one. The values sit out of order in the block and in order in the queue, which is the whole point of the indices.

## What it costs

- An offer is one write, one modulo and two counters.
- A poll is one read, one modulo and two counters.
- The space is the block's length, whether the ring is full or not.

## Where it goes wrong

- Growing the block instead of refusing, which turns a circular queue into a bounded-looking queue that is not bounded.
- Writing at the size instead of at the tail, which overwrites the front once the ring has wrapped.
- Moving the head with the size rather than with the modulo, which walks off the block.
- Leaving the tail where it was after a refusal, which is correct here and wrong in a class that grows.
- Reading the block's length as the size, which reports a full ring as soon as it is created.
- Counting a wrap whenever an offer happens, rather than only when the tail passes the last cell.


![Diagram: the ring and its three numbers](../diagrams/ri-ring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A head, a tail and a size"]
 A --> B["The tail is head plus size"]
 B --> C["Both wrap past the last cell"]
```

</details>

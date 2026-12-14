[Queue](../README.md) | [Repository root](../../README.md)

# A Ring With Two Open Ends

## The shape

`RingDeque` keeps one block and three numbers, the same three the circular queue kept: `head` is the index of the front value, `tail` is the index of the free cell behind the back value, and `size` is how many values are waiting. The length is the block's own.

The invariant is again one line, `tail == (head + size) % length`, and it survives a front write and a back removal without being maintained by hand, because each of those moves an index and the size together in the direction that keeps the sum right.

## The four moves

- `addFirst` moves the head back with `(head - 1 + length) % length`, then writes.
- `addLast` writes at the tail, then moves the tail on with `(tail + 1) % length`.
- `pollFirst` reads at the head, then moves the head on.
- `pollLast` moves the tail back, then reads at the tail.

Every move touches one cell and one counter. Nothing is shifted, and nothing is copied.

## Why the order of the two steps differs

The head and the tail point at different things. The head points at a value that is in the deque; the tail points at a cell that is not. So a write at the front has to move first, because writing at the head before moving would overwrite the oldest value. A write at the back has to write first, because moving the tail before writing would skip the free cell it was pointing at and write into a cell that still holds a value.

The same asymmetry shows in the removals. A front removal reads first, because the value is at the head. A back removal moves first, because the back value sits one cell behind the tail.

## Why the size still cannot be dropped

A full deque and an empty deque can both have `head == tail`, and the lesson puts a full deque in exactly that state: four values, head two, tail two. Only the size tells the two states apart. Keeping it also gives the peak, the emptiness test and the full test in one read each.

## What it costs

- A write or a removal is one read or one write, one modulo and two counters, at either end.
- A peek at either end is one modulo and one read.
- The space is the block's length, full or not.

## Where it goes wrong

- Moving the head forward on a front write, which turns the deque into a queue that writes over its own front.
- Writing before moving on a front write, which overwrites the oldest value with the newest one.
- Dropping the `+ length` before the modulo, which produces a negative index as soon as the head is at zero.
- Reading the back at the tail instead of one cell behind it, which answers a value that is not in the deque.
- Treating `head == tail` as empty, which reports a full deque as empty.
- Growing the block instead of refusing, which turns a bounded deque into a list with a promise.


![Diagram: the two ends on one ring](../diagrams/dq-ring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A head, a tail and a size"]
 A --> B["addFirst moves the head back"]
 B --> C["pollLast moves the tail back"]
```

</details>

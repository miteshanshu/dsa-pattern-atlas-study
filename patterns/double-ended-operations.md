[Patterns](../README.md) | [Repository root](../README.md)

# Double-Ended Operations

## Central idea and why it works

A deque is a container with two open ends, so it has four moves rather than two: a write at the front, a write at the back, a removal at the front and a removal at the back. What makes the pattern work is that each end owns exactly one index, and each move is one index step plus one read or write, so no value ever shifts and neither end is more expensive than the other.

The rules:

- A front write moves its index back before it writes, because the front index points at a value that is still in the container.
- A back write writes before it moves its index, because the back index points at a free cell.
- A front removal reads before it moves, and a back removal moves before it reads, for the same reason in reverse.
- The step back is `(index - 1 + length) % length`; dropping the addition of the length produces a negative index as soon as the index is zero.
- The size is kept, because a full deque and an empty deque can both have the two indices on the same cell.
- A bounded deque refuses a write at either end and leaves both indices where they are when it does.

## Complexity and when to choose it

Every move is constant time, because each one touches one cell and two counters. The space is the block's length in a ring, and the peak size in a growing container.

Choose a deque when work arrives and leaves at both ends: a sliding window that drops the oldest value and also the smallest, a browser history, a work-stealing queue, or a line where a participant who is not finished returns at the back. Choose a bounded ring when the ceiling is part of the design, and a growing container when the size is nobody's business.

## Template implementation

The row's engine: a front write that moves the head back before it writes.

```java
    public boolean addFirst(int value) {
        if (isFull()) {
            refused++;
            return false;
        }
        head = (head - 1 + values.length) % values.length;
        values[head] = value;
        size++;
        frontWrites++;
        peak = Math.max(peak, size);
        return true;
    }
```

## Where it goes wrong

- Moving the head forward on a front write, which writes over the value that was at the front.
- Writing before the head moves on a front write, which replaces the oldest value with the newest.
- Leaving out the addition of the length before the modulo, which produces a negative index at the block's first cell.
- Reading the back at the tail rather than one cell behind it, which answers a value that is not in the container.
- Treating equal indices as empty, which reports a full deque as empty.
- Refusing a write but still moving an index, which corrupts the layout only after many calls.
- Using a deque where a stack or a queue would do, which adds an end nobody calls and hides which end the code depends on.


![Diagram: the pattern in three steps](diagrams/double-ended-operations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Both ends are open"]
 A --> B["Each end moves one index"]
 B --> C["A full deque refuses both writes"]
```

</details>

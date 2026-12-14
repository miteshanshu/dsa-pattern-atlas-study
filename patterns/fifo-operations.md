[Patterns](../README.md) | [Repository root](../README.md)

# FIFO Operations

## Central idea and why it works

First in, first out is one rule with four consequences: a value enters at the back, leaves at the front, can be read at the front without leaving, and cannot pass the values that arrived before it. A queue is the container that keeps that rule, and every operation on it is one of those four.

The rules:

- An offer writes at the back and answers whether the value was taken, so a bounded queue can refuse without throwing.
- A poll reads the front, removes it, and refuses on an empty queue rather than answering a value that could be real data.
- A peek reads the front and changes nothing, which is what makes it different from a poll.
- The size and the capacity are two different numbers, and the peak is a third; a queue that reports one of them as another is lying about what happened.
- The two ends stay apart, so an arrival and a departure never touch the same cell and neither has to move the values between them.

## Complexity and when to choose it

Every operation is constant time, because each one touches one end and a counter. The space is the capacity in a bounded ring and the peak size in a growing container.

Choose a queue whenever work has to be handled in the order it arrived: a stream of requests, a window of recent values, a breadth first walk, or a simulation where a participant who cannot act now goes to the back. Choose a bounded ring when refusing is part of the design and a growing container when the size is nobody's business.

## Template implementation

The row's engine: a bounded offer that answers whether the value was taken.

```java
    public boolean offer(int value) {
        if (size == values.length) {
            refused++;
            return false;
        }
        values[(head + size) % values.length] = value;
        size++;
        accepted++;
        peak = Math.max(peak, size);
        return true;
    }
```

## Where it goes wrong

- Answering a sentinel such as -1 from an empty poll, which cannot be told apart from real data.
- Growing a bounded queue on a refused offer, which turns its capacity into a suggestion.
- Writing at the size instead of at head plus size, which overwrites the front of the queue.
- Forgetting the modulo on the write, which walks off a block that has already wrapped.
- Counting refused offers as accepted ones, which reports values that never entered.
- Reading the capacity as the size, which reports a full queue the moment it is created.
- Rotating a line without a lap counter, which loops forever when nobody left wants the sandwich on top.


![Diagram: the pattern in three steps](diagrams/fifo-operations.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The oldest value leaves first"]
 A --> B["Both ends are kept cheap"]
 B --> C["Refusals are part of the contract"]
```

</details>

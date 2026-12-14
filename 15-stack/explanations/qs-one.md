[Stack](../README.md) | [Repository root](../../README.md)

# One Queue, Rotated on Pop

## The shape

One queue holds every value. A push puts the new value at the back, which is the only place a queue accepts a value, and does nothing else. A pop has to remove the newest value, which sits at the back, so the queue is rotated until that value reaches the front.

A rotation is one move: take the value at the front and put it at the back. Every rotation shifts the whole line by one place and keeps the relative order of the values, so `n - 1` rotations bring the last value to the front and leave the rest in the order they had.

## The pop, step by step

With the queue holding `1`, `2`, `3` from front to back:

- Rotate once: the queue holds `2`, `3`, `1`.
- Rotate again: the queue holds `3`, `1`, `2`.
- The front is now the newest value, so remove it and return `3`.
- The queue holds `1`, `2`, which is exactly the stack's remaining content.

Two rotations for a queue of three values, and the removal itself is one dequeue.

## The top

A top has to answer without changing the stack, and the newest value is again at the back. The same rotation brings it to the front, but the value is put back at the back after it is read, which restores the order the queue had before the call.

For the same three values, one rotation brings `3` to the front, the read returns `3`, and putting it at the back gives `1`, `2`, `3` again. The stack looks untouched, and the caller cannot tell that anything moved.

## The cost

A push is one enqueue, which is constant. A pop and a top are each `n - 1` rotations plus one removal, which is linear in the number of values held. A run of pops therefore costs the sum of the sizes, which is quadratic in the number of values pushed.

The form is worth choosing when pushes are many and removals are few, or when the follow-up question asks for a single queue and this is the only shape that answers it.

## Where it goes wrong

- Rotating `n` times instead of `n - 1`, which puts the newest value back at the back and returns the oldest.
- Forgetting to put the value back after a top, which silently removes the newest value.
- Rotating before checking for an empty queue, which asks for the size of nothing.
- Counting the removal as a rotation, which reports a move that never happened.

![Diagram: one queue rotated on pop](../diagrams/qs-one.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One queue holds all values"]
 A --> B["Rotate until the newest is in front"]
 B --> C["Take it out"]
 C --> D["The rest keep their order"]
```

</details>

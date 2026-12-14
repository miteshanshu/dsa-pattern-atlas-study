[Stack](../README.md) | [Repository root](../../README.md)

# Min Stack

## The row and what it asks

Every row so far used a stack to answer a question about a sequence. This row asks the stack to answer a second question about itself: what is the smallest value it holds right now, in one step, at any moment, while values are pushed and popped.

The design is the classic min stack: `push`, `pop`, `top` and `getMin`, all in constant time. The interesting part is that a plain stack can answer the first three for free and cannot answer the fourth without a scan, so the minimum has to be carried somewhere as the stack grows and shrinks.

The row has two mapped techniques and neither had a guide before it, so this row creates both: [Auxiliary Stack](../../patterns/auxiliary-stack.md) and [Encoded Minimum](../../patterns/encoded-minimum.md), each with its own diagram.

## Why a scan is not enough

`getMin` can always be answered by walking the whole stack, and that is the route this row keeps as the reference. It costs as much as the stack is tall, so a long run of pushes and queries turns a constant time question into a linear one, which is exactly what the interview question is about.

## Two ways to carry the minimum

The first form keeps a second stack beside the values. Every push puts the smallest value so far on the minimum stack, and every pop removes one entry from each, so the top of the minimum stack is the answer and the two stacks are always the same height.

The second form keeps one stack and stores an encoded entry whenever a value arrives that is smaller than the current minimum. The entry is twice the value minus the old minimum, which is negative, and that negative entry is the signal that this position changed the minimum, so a pop can work out the old minimum again from the entry and the current one.

## What the row counts

- One push per value, and one pop per removal.
- One extra entry per push in the auxiliary form, and no extra entry in the encoded form.
- One minimum read per query, which is a peek in both forms.
- The size of the stack, which the two forms keep equal.

## The lesson sequence

Push `5`, push `2`, push `7`, then pop twice.

- After the three pushes the minimum is `2`, in both forms.
- The first pop removes `7` and the minimum is still `2`.
- The second pop removes `2`, and the minimum becomes `5`, which the auxiliary form reads from the top of its second stack and the encoded form recovers from a negative entry.

Three pushes, two pops and three minimum reads, with one value left.

## What the answer has to keep true

- Both forms agree with the scan reference on two hundred random sequences of pushes, pops, tops and minimum queries.
- A repeated minimum survives one pop, because the auxiliary form pushes an equal minimum too and the encoded form only encodes a strictly smaller value.
- Negative values are encoded correctly, because the encoded entry is compared with the current minimum rather than with zero.
- An empty stack refuses `pop`, `top` and `getMin` instead of returning a guess.

## Where this goes next

The next row builds a stack out of queues, where the cost moves from memory to the number of moves. The practice problems here halve an array by taking minimums and maximums in turn, and count how many numbers share a frequency.

![Diagram: the min stack in four steps](../diagrams/21-min-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push a value"]
 A --> B["Keep the minimum too"]
 B --> C["Read the minimum at once"]
 C --> D["Pop and restore the old one"]
```

</details>


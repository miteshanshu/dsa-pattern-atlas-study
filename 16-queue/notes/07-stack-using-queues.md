[Queue](../README.md) | [Repository root](../../README.md)

# Stack Using Queues

## The row and what it asks

The row before this one built a queue out of stacks. This row reverses the trick and takes away the stack: the only container allowed is a queue, and the structure has to answer last in, first out.

A queue hands out the value that arrived first. A stack has to hand out the value that arrived last, and in a line that value is at the back, where nothing can reach it. So the work of this row is a single move: walk the newest value from the back to the front before it is removed.

## The guide this row reuses

The row's single mapped technique is Queue Rotation, and it already has a guide from the stack chapter, where a rotation walked a line of positions to reveal cards in order. This row reuses [Queue Rotation](../../patterns/queue-rotation.md) and adds itself to that label's reviewed rows; it creates no new guide and no new guide diagram, and the guide's template implementation, taken from `pop` on the rotating stack, is the same move this row's engine makes.

## The one container

- A push is one enqueue at the back of the line.
- A pop rotates the line `size - 1` times, which brings the newest value to the front, and then removes it.
- A peek rotates the same way, reads the front, and rotates once more to put the value back where it was.
- The size is the queue's size, because there is nowhere else for a value to sit.
- The counters record pushes, pops, peeks, rotations and the peak size, so the cost of every call is visible.

## The lesson

The queue starts empty with two cells.

- Pushes of `1`, `2` and `3` join the back of the line, which grows to hold them. The line reads `1 2 3` from front to back, and no rotation has happened.
- A peek rotates twice, reads `3`, and rotates once more, so the line is back to `1 2 3`. Three rotations bought one read and left the queue unchanged.
- The drain pops `3`, then `2`, then `1`: two rotations, then one, then none, which is ten rotations for five values and seven for this script's five calls.
- Two more pushes of `4` and `5` fill the line again, and the second drain answers `5` then `4`.
- The counts are five pushes, five pops, one peek, seven rotations and a peak of three.

The same script on the two-queue variant costs four moves instead of seven rotations, because that variant pays at the push. Both totals are one move per value per call in the worst case, which the next pages work out.

## What the answer has to keep true

- The order out is the reverse of the order in, across any number of calls.
- A pop rotates `size - 1` times and never `size`, because `size` rotations restore the line unchanged.
- A peek puts the value back, so a read leaves the structure as it found it.
- A pop and a peek refuse on an empty stack rather than answering a sentinel.
- The stack agrees with a plain stack on hundreds of random scripts, in the tests and in the native harness.

## Where this goes next

The next row keeps the queue and asks for the whole line in reverse, which a stack does in one pass and a recursion does with no extra container at all.


![Diagram: one queue, one rotation rule](../diagrams/07-stack-using-queues.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A push joins the back of the line"]
 A --> B["A pop rotates the newest to the front"]
 B --> C["The queue is the only container"]
```

</details>

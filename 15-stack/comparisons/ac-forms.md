[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to simulate the row

## The three forms

- Rescan the pairs: find the first right mover followed by a left mover, settle that pair, and start again from the left, which is quadratic because every settlement restarts the scan.
- One stack pass: keep the standing asteroids, compare a left arrival with the top, and settle it in one visit, which is linear.
- A list with an index: keep a list and step an index back after a removal, which is linear in the same way but does the removal with shifting.

## On the lesson

- The pair scan reads six asteroids to settle one collision on three.
- The stack pass reads four, because the third asteroid is compared once and then dropped.
- Both keep five and ten, and both agree on every random row of the same shape.

## What separates them

The pair scan is the definition written out: it looks for a collision, settles it, and starts over, so the work is the number of collisions times the length. The stack pass never restarts, because the top is always the next asteroid a left mover can meet, and the work is bounded by the length.

The list route is the same idea with the cost moved into the container. Removing from the middle of a list shifts every element after it, so its work is the removals times the length again, even though its index logic looks linear.

## When each is the answer

- A short row, or a proof of the definition, where the pair scan is easiest to trust.
- A long row, where the stack pass is the only route that fits.
- A row that needs the collisions themselves, where both routes have to record the pairs as they settle them.
- A stream of asteroids arriving over time, where the stack is the only route that works at all, because the earlier asteroids are already gone.

![Diagram: Three routes](../diagrams/ac-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Scan the pairs again"]
 A --> B["One stack pass"]
 B --> C["Simulate the process"]
```

</details>


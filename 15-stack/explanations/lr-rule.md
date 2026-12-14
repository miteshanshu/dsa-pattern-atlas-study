[Stack](../README.md) | [Repository root](../../README.md)

# The rule that closes a bar

## The invariant

The stack holds the indices of bars that are still open, and their heights increase from the bottom to the top. A bar is open while no shorter bar has arrived, and every open bar can still be the shortest bar of a wider run.

The order is kept by the pops: a bar is pushed only after every open bar at least as tall has been closed.

## The loop

For each position from zero to the length:

- Read the height at this position, using zero when the position is the length.
- While the stack is not empty and the open bar at the top is at least as tall, pop it, take its width as this position minus the index below it on the stack minus one, and record its area.
- Push this position when it is a real bar.

The comparison is at least as tall, so an equal bar closes the one before it. That is what makes a run of equal bars report its full width at the last of them instead of reporting each bar as a run of one.

## Why the width is right

Suppose the stack holds the bars at zero and three, and a shorter bar arrives at five. The bar at three closes with a width of five minus zero minus one, which is four, and those are exactly the bars three and four. Every bar in that gap is at least as tall as the closed bar, because otherwise it would have closed it earlier.

The bar below on the stack is the nearest bar that is strictly shorter, so the gap between the two is the widest run in which the closed bar is the shortest.

## Why the total work is linear

Each bar is pushed once and popped once, so the pops over the whole pass are bounded by the length, and the final zero closes whatever is left without a second loop.

## What the pass cannot do

It gives the area, and not which bars made it. A question that needs the run itself keeps the index of the widest area as well, and a question about water between bars needs both walls rather than the shortest bar in a run.

![Diagram: Bars increase upward](../diagrams/lr-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Bars increase upward"]
 A --> B["A shorter bar pops"]
 B --> C["The popped bar finds width"]
 C --> D["The new bar waits"]
```

</details>


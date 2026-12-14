[Stack](../README.md) | [Repository root](../../README.md)

# The rule that closes a basin

## The invariant

The stack holds the bars whose basin is still open, and their heights fall from the bottom to the top. The top is the lowest open bar, which is the floor of the next basin to close.

## The loop

For each bar:

- Read its height.
- While the stack is not empty and the arriving bar is taller than the top, pop the floor, and stop if the stack is now empty, because a floor with no left wall holds nothing.
- Otherwise take the new top as the left wall, the width as the distance between the walls minus one, and the depth as the lower of the two walls minus the floor, and add width times depth.
- Push this bar.

The comparison is strictly taller, so equal bars do not close each other. A flat run therefore holds nothing, which is right, because no bar of a flat run has a wall above it on both sides.

## Why the depth is the lower wall

Water cannot stand higher than the shorter of its two walls. The floor is the bar that was popped, and the depth above it is the height of the shorter wall minus the floor's own height, which is what the pass adds for every closed basin.

## Why the width is right

The width is the gap between the left wall and the arriving bar, which are the nearest taller bars on each side of the floor. Every bar in that gap is at least as tall as the floor, because otherwise it would have closed the floor earlier, so the water spans the whole gap at that depth.

## Why the total work is linear

Every bar is pushed once and popped at most once, so the pops over the whole pass are bounded by the length, and the single read per bar is all the pass needs.

## What the pass cannot do

It gives the water, not where it stands. A question that needs the shape of the surface keeps the walls as it goes, and a question that asks how many basins there are needs a count rather than a sum.

![Diagram: A basin needs two walls](../diagrams/tr-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A basin needs two walls"]
 A --> B["The floor is popped"]
 B --> C["Width times depth"]
```

</details>


[Stack](../README.md) | [Repository root](../../README.md)

# The three histogram shapes

## Why the shapes matter

The stack costs one push and one pop per bar whatever the heights are, but the shape decides when the areas are measured and how tall the stack gets.

## A rising run

One, two, three, four. Every bar is taller than the top, so nothing closes until the zero at the end.

- Four pops, all at the end.
- The stack grows to the length of the histogram, which is the worst case for space.
- The largest area is six, from the run of the three and the four at height three.

## A falling run

Four, three, two, one. Every bar closes the one before it as it arrives.

- Four pops, one at each bar after the first.
- The stack never holds more than one bar.
- The largest area is six, from the four and the three at height three.

## A run of equal bars

Three, three, three. Each bar closes the one before it, because a bar at least as tall is closed.

- Three pops.
- The last of the equal bars is measured with the full width, so the area is nine.
- Reading the comparison the other way would measure each bar as a run of one and lose the nine.

![Diagram: Rising bars close at the end](../diagrams/lr-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rising bars close at the end"]
 A --> B["Falling bars close at once"]
 B --> C["Equal bars close each other"]
```

</details>


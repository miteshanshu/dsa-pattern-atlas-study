[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- A scan of both walls at every cell: read the tallest bar to the left and the tallest bar to the right of each cell, and add the lower of the two minus the cell, which is quadratic in the bars.
- A decreasing stack: keep the bars whose basin is open, pop a floor when a taller bar arrives, and add the water between the two walls, which is linear.
- Two pointers from the ends: settle the shorter side one step at a time, which is linear and needs no stack at all.

## On the lesson bars

- The scan reads forty two bars on six bars, because the deepest cell reads all six twice.
- The stack makes six pushes, five pops and six reads, and leaves one bar open.
- The pointers take five steps, which is one per bar after the first.
- All three give nine, which is the check that the walls and the floors are being read the same way.

## What separates them

The scan is the definition written out: it asks both questions at every cell and pays for them every time. The stack answers the same question from the left side only, and it carries the floors so that each is closed once. The pointers carry no floors at all, because the shorter side settles the cell without ever knowing where the far wall is.

The stack and the pointers also differ in what they report. The stack knows every basin it closed, so it can name the walls and the floor of each one. The pointers know only the running maximum on each side, so they give the total and not the shape.

## When each is the answer

- A short array, or a proof of the definition, where the scan is easiest to trust.
- A question that needs the basins themselves, such as how many separate pools there are, where the stack is the natural read.
- A question about the total only, where the pointers are the cheapest route and use two integers instead of a stack.
- A two dimensional grid of heights, where neither of these is enough and the border has to be drained with a heap.

![Diagram: Scan both walls](../diagrams/tr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Scan both walls"]
 A --> B["A decreasing stack"]
 B --> C["Two pointers inward"]
```

</details>

